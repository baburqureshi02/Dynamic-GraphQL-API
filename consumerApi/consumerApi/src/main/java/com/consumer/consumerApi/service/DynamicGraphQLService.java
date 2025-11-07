package com.consumer.consumerApi.service;

import com.consumer.consumerApi.entity.ChannelTemplate;
import com.consumer.consumerApi.repository.ChannelTemplateRepository;
import graphql.ExecutionResult;
import graphql.GraphQL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DynamicGraphQLService {

    @Autowired
    private GraphQL graphQL;

    @Autowired
    private ChannelTemplateRepository templateRepository;

    public Object executeQuery(String templateName, Map<String, String> requestBody) throws Exception {
        ChannelTemplate template = templateRepository.findById(templateName)
                .orElseThrow(() -> new RuntimeException("Template not found: " + templateName));
        if (!template.isActive()) {
            throw new RuntimeException("Consumer API is inactive – request denied.");
        }

        List<String> allowedRequestFields = Arrays.asList(template.getRequestFields().split(","));


        for (String requiredField : allowedRequestFields) {
            if (!requestBody.containsKey(requiredField)) {
                throw new IllegalArgumentException("Missing required request field: " + requiredField);
            }
        }
        for (String requestedField : requestBody.keySet()) {
            if (!allowedRequestFields.contains(requestedField)) {
                throw new IllegalArgumentException("Request field '" + requestedField + "' is not allowed by this template.");
            }
        }

        String criteriaString = requestBody.entrySet().stream()
                .map(entry -> String.format("%s: \"%s\"", entry.getKey(), entry.getValue()))
                .collect(Collectors.joining(", "));

        String responseFields = template.getSelectedFields().replace(",", " ");

        String dynamicQuery = String.format(
                "query { findCustomers(criteria: {%s}) { ucicId %s } }",
                criteriaString,
                responseFields
        );

        ExecutionResult executionResult = graphQL.execute(dynamicQuery);
        if (!executionResult.getErrors().isEmpty()) {
            throw new RuntimeException("Error executing GraphQL query: " + executionResult.getErrors());
        }

        return executionResult.getData();
    }
}