package com.mooi.service.security.service;

import com.mooi.service.security.security.config.RabbitMQConfig;
import com.mooi.shared.dto.EmailRequest;
import jakarta.annotation.PostConstruct;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationPublisher {

    private final RabbitTemplate rabbitTemplate;

    public NotificationPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendWelcomeEmail(String toEmail, String name, String activationCode) {
        EmailRequest email = new EmailRequest();
        email.setTo(toEmail);
        email.setUsername(name);
        email.setActivationCode(activationCode);

        rabbitTemplate.convertAndSend(RabbitMQConfig.WELCOME_QUEUE, email);
    }


//    public void sendWelcomeEmail(String toEmail) {
//        EmailRequest email = new EmailRequest(toEmail, "Bienvenido a Mooi", "Gracias por registrarte");
//        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE, email);
//    }

    @PostConstruct
    public void debugConverter() {
        System.out.println(">>> Converter usado: " + rabbitTemplate.getMessageConverter().getClass().getName());
    }
}




//@Service
//public class NotificationPublisher {
//
//    private final RabbitTemplate rabbitTemplate;
//
//    public NotificationPublisher(RabbitTemplate rabbitTemplate) {
//        this.rabbitTemplate = rabbitTemplate;
//    }
//
//    public void sendWelcomeEmail(String toEmail) {
//        EmailRequest email = new EmailRequest(
//                toEmail,
//                "Bienvenido a Mooi Business",
//                "Gracias por registrarte en nuestra plataforma."
//        );
//
////        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE, email);
//        rabbitTemplate.convertAndSend("email.notifications", email);
//    }
//
//}
