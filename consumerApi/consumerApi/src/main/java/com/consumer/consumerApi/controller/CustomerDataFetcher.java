package com.consumer.consumerApi.controller;

import com.consumer.consumerApi.dto.CustomerSearchCriteria;
import com.consumer.consumerApi.entity.Customer;
import com.consumer.consumerApi.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class CustomerDataFetcher {

    @Autowired
    private CustomerRepository customerRepository;

    @QueryMapping
    public List<Customer> findCustomers(@Argument CustomerSearchCriteria criteria) {

        Specification<Customer> spec = (root, query, builder) -> null;

        if (criteria.getUcicId() != null) {
            spec = spec.and((root, query, builder) -> builder.equal(root.get("ucicId"), criteria.getUcicId()));
        }
        if (criteria.getFirstName() != null) {
            spec = spec.and((root, query, builder) -> builder.like(root.get("firstName"), "%" + criteria.getFirstName() + "%"));
        }
        if (criteria.getLastName() != null) {
            spec = spec.and((root, query, builder) -> builder.equal(root.get("lastName"), criteria.getLastName()));
        }
        if (criteria.getEmail() != null) {
            spec = spec.and((root, query, builder) -> builder.equal(root.get("email"), criteria.getEmail()));
        }
        if (criteria.getPhoneNumber() != null) {
            spec = spec.and((root, query, builder) -> builder.equal(root.get("phoneNumber"), criteria.getPhoneNumber()));
        }
        if (criteria.getGender() != null) {
            spec = spec.and((root, query, builder) -> builder.equal(root.get("gender"), criteria.getGender()));
        }

        return customerRepository.findAll(spec);
    }
}