package com.example.demo;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ProducingService {

    @Autowired
    private KafkaTemplate<Integer,String> template;

    public void sendToKafka() {
        ProducerRecord message = new ProducerRecord("thing1","hello from producer!!");

        CompletableFuture<SendResult<Integer, String>> future = template.send(message);
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println("message sent succesfully");
            }
            else {
                System.out.println("failed!");
            }
        });
    }
}
