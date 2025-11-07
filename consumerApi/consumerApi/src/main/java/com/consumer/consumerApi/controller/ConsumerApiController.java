package com.consumer.consumerApi.controller;

import com.consumer.consumerApi.service.DynamicGraphQLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/data")
public class ConsumerApiController {

    @Autowired
    private DynamicGraphQLService dynamicGraphQLService;

    @PostMapping("/{templateName}")
    public ResponseEntity<Object> fetchData(
            @PathVariable String templateName,
            @RequestBody Map<String, String> requestBody) {
        try {
            Object result = dynamicGraphQLService.executeQuery(templateName, requestBody);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}