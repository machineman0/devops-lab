package com.devopslab.worker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TaskListener {

    private static final Logger log = LoggerFactory.getLogger(TaskListener.class);
    private final String host = System.getenv().getOrDefault("HOSTNAME", "local");

    @RabbitListener(queues = WorkerApplication.QUEUE)
    public void handle(String text) throws InterruptedException {
        log.info("[{}] received: {}", host, text);
        Thread.sleep(3000); // simulate slow work
        log.info("[{}] done: {}", host, text);
    }
}