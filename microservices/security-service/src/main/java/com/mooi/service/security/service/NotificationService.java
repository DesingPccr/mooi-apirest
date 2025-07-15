package com.mooi.service.security.service;

import com.mooi.service.security.model.Notifications;
import com.mooi.service.security.repository.NotificationsRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

public class NotificationService {
//    @Service
//    public class NotificationPublisher {
//
//        private final RabbitTemplate rabbitTemplate;
//
//        public NotificationPublisher(RabbitTemplate rabbitTemplate) {
//            this.rabbitTemplate = rabbitTemplate;
//        }
//
//        public void sendWelcomeEmail(String to) {
//            EmailRequest email = new EmailRequest(
//                    to,
//                    "Bienvenido a Mooi Business",
//                    "Gracias por registrarte en nuestra plataforma."
//            );
//
//            rabbitTemplate.convertAndSend("email.notifications", email);
//        }
//    }

    private final NotificationsRepository repository;
    private final RabbitTemplate rabbitTemplate;

    public NotificationService(NotificationsRepository repository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public void createAndQueueNotification(String email, String subject, String body) {
        Notifications notif = new Notifications();
//        notif.setUserEmail(email);
//        notif.setSubject(subject);
//        notif.setBody(body);
//        notif.setStatus("PENDING");

        notif = repository.save(notif);

        // Enviar solo el ID a RabbitMQ
        rabbitTemplate.convertAndSend("notification.ids", notif.getId());
    }
}
