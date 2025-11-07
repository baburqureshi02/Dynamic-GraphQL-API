package com.consumer.consumerApi.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {
    @Id
    private String ucicId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String gender;
    private String fatherName;
}