package com.jj.kafka.controller;

import com.jj.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    
    @GetMapping("/get-course")
    public String  getCourse()
    {
        return  kafkaService.getMessage();
    }

}
