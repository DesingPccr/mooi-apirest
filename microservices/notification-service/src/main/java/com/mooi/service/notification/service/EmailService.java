package com.mooi.service.notification.service;

import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;


@Service
public class EmailService {

    @Value("${mail.from}")
    private String from;

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    public EmailService(JavaMailSender mailSender, SpringTemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendWelcomeEmail(String to, String username, String activationCode) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            Context context = new Context();
            context.setVariable("username", username);
            context.setVariable("activationCode", activationCode);

            String html = templateEngine.process("welcome-template.html", context);

            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("Bienvenido a Mooi");
            helper.setText(html, true);

            mailSender.send(message);
        } catch (Exception e) {
            Logger logger = LoggerFactory.getLogger(EmailService.class);
            logger.error("Error sendWelcomeEmail - {}",  e.getMessage(), e);
        }
    }
}

