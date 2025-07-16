package com.mooi.web.apigateway.filter;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class LoggingGlobalFilter implements GlobalFilter, Ordered {

    private static final Logger logger = LoggerFactory.getLogger(LoggingGlobalFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long start = System.currentTimeMillis();

        return chain.filter(exchange)
                .doOnSuccess(aVoid -> {
                    long duration = System.currentTimeMillis() - start;
                    logger.info("[{}] {} {} -> {} ({} ms)",
                            exchange.getRequest().getId(),
                            exchange.getRequest().getMethod(),
                            exchange.getRequest().getURI(),
                            exchange.getResponse().getStatusCode(),
                            duration);
                })
                .doOnError(throwable -> {
                    logger.error("[{}] ERROR en {} {}: {}",
                            exchange.getRequest().getId(),
                            exchange.getRequest().getMethod(),
                            exchange.getRequest().getURI(),
                            throwable.getMessage(), throwable);
                });
    }

    @Override
    public int getOrder() {
        return -1; // Se ejecuta lo más pronto posible
    }
}
