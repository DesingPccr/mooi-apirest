package com.mooi.service.notification.listener;

import com.mooi.service.notification.config.RabbitMQConfig;
import com.mooi.service.notification.service.EmailService;
import com.mooi.shared.dto.EmailRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EmailListener {

    private final EmailService emailService;

    public EmailListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = RabbitMQConfig.WELCOME_QUEUE)
    public void sendEmail(EmailRequest request) {
        try {
            emailService.sendWelcomeEmail(request.getTo(), request.getUsername(), request.getActivationCode());
        } catch (Exception e) {
            Logger logger = LoggerFactory.getLogger(EmailListener.class);
            logger.error("Error sending email to {}: {}", request.getTo(), e.getMessage(), e);
        }

    }

//    private static final Logger logger = LoggerFactory.getLogger(EmailListener.class);
//    private final JavaMailSender mailSender;
//
//    public EmailListener(JavaMailSender mailSender) {
//        this.mailSender = mailSender;
//    }
//
//    @RabbitListener(queues = RabbitMQConfig.QUEUE)
//    public void sendEmail(EmailRequest request) {
//        try{
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setTo(request.to());
//            message.setSubject(request.subject());
//            message.setText(request.body());
//            message.setFrom("noreply@mooibusiness.com");
//
//            mailSender.send(message);
//            logger.info("Correo enviado exitosamente a: {}", request.to());
//        } catch (Exception e) {
//            logger.error("Error al enviar correo a {}: {}", request.to(), e.getMessage(), e);
//        }
//    }
}


//public class EmailListener {
//    private static Logger loger = LoggerFactory.getLogger(EmailListener.class);
//    private final JavaMailSender mailSender;
//
//    public EmailListener(JavaMailSender mailSender) {
//        this.mailSender = mailSender;
//    }
//
//    @RabbitListener(queues = RabbitMQConfig.QUEUE)
//    public void sendEmail(EmailRequest request) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo(request.to());
//        message.setSubject(request.subject());
//        message.setText(request.body());
//        message.setFrom("noreply@mooibusiness.com");
//
//        mailSender.send(message);
//
//        loger.info("✅ Correo enviado exitosamente a: {}", request.to());
//    }
//}
