package com.mooi.service.security.security.config;

import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.encoder.Encoder;
import ch.qos.logback.classic.spi.ILoggingEvent;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Setter
@Getter
public class SeqSimpleHttpAppender extends AppenderBase<ILoggingEvent> {

    private String seqUrl;
    private String apiKey;
    private Encoder<ILoggingEvent> encoder;
    private RestTemplate restTemplate;
    private ExecutorService executorService;

    @Override
    public void start() {
        if (seqUrl == null || seqUrl.trim().isEmpty()) {
            addError("SEQ URL is required");
            return;
        }

        if (encoder == null) {
            addError("Encoder is required");
            return;
        }

        restTemplate = new RestTemplate();
        executorService = Executors.newFixedThreadPool(2); // Pool pequeño para no sobrecargar

        encoder.start();
        super.start();
        addInfo("SEQ Simple HTTP Appender started with URL: " + seqUrl);
    }

    @Override
    public void stop() {
        if (executorService != null) {
            executorService.shutdown();
        }

        if (encoder != null) {
            encoder.stop();
        }

        super.stop();
    }

    @Override
    protected void append(ILoggingEvent event) {
        if (!isStarted()) {
            return;
        }

        // Enviar de forma asíncrona
        CompletableFuture.runAsync(() -> {
            try {
                // Codificar el evento a JSON
                byte[] encodedEvent = encoder.encode(event);
                String jsonPayload = new String(encodedEvent, StandardCharsets.UTF_8);

                // Configurar headers
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("Accept", "application/json");

                // Agregar API Key si está configurada
                if (apiKey != null && !apiKey.trim().isEmpty()) {
                    headers.set("X-Seq-ApiKey", apiKey);
                }

                // Crear entity
                HttpEntity<String> entity = new HttpEntity<>(jsonPayload, headers);

                // Enviar
                ResponseEntity<String> response = restTemplate.exchange(
                        seqUrl,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                if (response.getStatusCode().is4xxClientError() || response.getStatusCode().is5xxServerError()) {
                    addWarn("SEQ returned status code: " + response.getStatusCode() + " for URL: " + seqUrl);
                }

            } catch (Exception e) {
                addWarn("Failed to send log to SEQ: " + e.getMessage());
            }
        }, executorService);
    }

    // Getters y Setters
//    public void setSeqUrl(String seqUrl) {
//        this.seqUrl = seqUrl;
//    }
//
//    public void setApiKey(String apiKey) {
//        this.apiKey = apiKey;
//    }
//
//    public void setEncoder(Encoder<ILoggingEvent> encoder) {
//        this.encoder = encoder;
//    }
//
//    public Encoder<ILoggingEvent> getEncoder() {
//        return encoder;
//    }
}