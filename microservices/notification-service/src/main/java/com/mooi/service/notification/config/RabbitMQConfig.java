package com.mooi.service.notification.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitMQConfig {
    public static final String WELCOME_QUEUE = "email.notifications";

    @Bean
    public Queue emailQueue() {
        return new Queue(WELCOME_QUEUE, true);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange("mooi.direct.exchange");
    }

    @Bean
    public Binding binding(Queue emailQueue, DirectExchange exchange) {
        return BindingBuilder.bind(emailQueue).to(exchange).with(WELCOME_QUEUE);
    }
}


//    public static final String QUEUE = "email.notifications";
//
//    // 1. Declaración de la cola
//    @Bean
//    public Queue emailQueue() {
//        return new Queue(QUEUE, true); // durable = true
//    }
//
//    // 2. Convertidor de mensajes JSON (Jackson)
//    @Bean
//    public MessageConverter jsonMessageConverter() {
//        return new Jackson2JsonMessageConverter();
//    }
//
//    // 3. RabbitTemplate que usa el convertidor
//    @Bean
//    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory,
//                                     MessageConverter messageConverter) {
//        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
//        rabbitTemplate.setMessageConverter(messageConverter);
//        return rabbitTemplate;
//    }



//    public static final String QUEUE = "email.notifications";
//
//    @Bean
//    public Queue emailQueue() {
//        return new Queue(QUEUE, true); // durable = true
//    }
//}
