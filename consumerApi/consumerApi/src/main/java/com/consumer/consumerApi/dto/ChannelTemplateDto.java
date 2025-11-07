package com.consumer.consumerApi.dto;

import lombok.Data;
import java.util.List;

@Data
public class ChannelTemplateDto {
    private String templateName;
    private List<String> selectedFields;
    private List<String> requestFields;
    private boolean active;
}