package com.consumer.consumerApi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ChannelTemplate {
    @Id
    private String templateName;
    private String requestFields;
    private String selectedFields;
    private boolean active;
    private int version;
}