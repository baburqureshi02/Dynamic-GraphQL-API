package com.consumer.consumerApi.dto;

import lombok.Data;

@Data
public class CustomerSearchCriteria {
    private String ucicId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String gender;
}