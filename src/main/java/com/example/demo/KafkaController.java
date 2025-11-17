package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KafkaController {

    @Autowired
    private ProducingService producingService;

    @PostMapping("/send")
    public String sendMessage() {
        producingService.sendToKafka();
        return "Message sent to Kafka!";
    }
}