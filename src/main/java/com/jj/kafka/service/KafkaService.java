package com.jj.kafka.service;

import com.jj.kafka.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

       private static final Logger logger = LoggerFactory.getLogger(KafkaService.class);
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @KafkaListener(topics="demo-topic",groupId = "group1")
    public void getMessageFromKafka(Course course)
    {
        message = course +" We got this data from kafka server topic";
        logger.info("MESSAGE SENT Consumer=>"+course);
        System.out.println(message);


    }
}
