package com.devopslab.backend;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "devopslab.tasks";
    public static final String QUEUE = "tasks.process";
    public static final String ROUTING_KEY = "task.created";

    @Bean
    DirectExchange tasksExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    Queue tasksQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }

    @Bean
    Binding tasksBinding(Queue tasksQueue, DirectExchange tasksExchange) {
        return BindingBuilder.bind(tasksQueue).to(tasksExchange).with(ROUTING_KEY);
    }
}