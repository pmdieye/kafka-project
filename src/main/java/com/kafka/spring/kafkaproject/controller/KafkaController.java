package com.kafka.spring.kafkaproject.controller;

import com.kafka.spring.kafkaproject.model.PageEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Random;

@RestController
public class KafkaController {

private final StreamBridge streamBridge;

    public KafkaController(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @GetMapping("/publish")
public PageEvent getEvent(String name, String topic){
    PageEvent pageEvent= PageEvent.builder()
            .name(name)
            .user(Math.random()>0.5?"U1":"U2")
            .date(new Date())
            .duration(new Random().nextLong(1000))
            .build();
    streamBridge.send(topic, pageEvent);
    return pageEvent;
}

}
