package com.kafka.spring.kafkaproject.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter@Setter@Builder
public class PageEvent {
    private String name;
    private String user;
    private Date date;
    private Long duration;
}
