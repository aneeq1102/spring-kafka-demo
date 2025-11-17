package com.example.demo;

import com.example.demo.config.ConsumerConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Service;

@Service
public class ConsumingService {


    @KafkaListener(topics = "thing1",groupId = "my-consumer-group")
    public void listen(Message<String> message) {
        String payload = message.getPayload();
        MessageHeaders headers = message.getHeaders();
        System.out.println("received playload");
        System.out.println(payload);
        System.out.println(headers);
    }
}
