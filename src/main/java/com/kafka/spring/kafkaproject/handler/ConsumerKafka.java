package com.kafka.spring.kafkaproject.handler;

import com.kafka.spring.kafkaproject.model.PageEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Component
public class ConsumerKafka {
    @Bean
    public Consumer<PageEvent> pageEventConsumer(){
        return (input)->{
            System.out.println("**************************************");
            System.out.println(input.getDate().toString());
        };
    }
    @Bean
    public Supplier<PageEvent> pageEventSupplier(){
        return ()->{
            return PageEvent.builder()
                    .name(Math.random()>0.5?"P1":"P2")
                    .user(Math.random()>0.5?"U1":"U2")
                    .date(new Date())
                    .duration(10+new Random().nextLong(1000))
                    .build();
        };
    }
}
