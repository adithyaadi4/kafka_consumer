package com.example.kafka_consumer.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {
    Logger logger= LoggerFactory.getLogger(KafkaMessageListener.class);
    @KafkaListener(topics="topic-4",groupId = "c-group")
    public void consume1(String message){
        logger.info("message has been consumed by consumer1",message);
    }
    @KafkaListener(topics="topic-4",groupId = "c-group")
    public void consume2(String message){
        logger.info("message has been consumed by consumer2",message);
    }
    @KafkaListener(topics="topic-4",groupId = "c-group")
    public void consume3(String message){
        logger.info("message has been consumed by consumer3");
    }
    @KafkaListener(topics="topic-4",groupId = "c-group")
    public void consume4(String message){
        logger.info("message has been consumed by consumer4");
    }
}
