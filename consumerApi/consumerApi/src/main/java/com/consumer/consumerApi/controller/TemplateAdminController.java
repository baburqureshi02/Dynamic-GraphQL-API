package com.consumer.consumerApi.controller;

import com.consumer.consumerApi.dto.ChannelTemplateDto;
import com.consumer.consumerApi.entity.ChannelTemplate;
import com.consumer.consumerApi.service.DynamicGraphQLService;
import com.consumer.consumerApi.service.TemplateAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/templates")
public class TemplateAdminController {

    @Autowired
    private TemplateAdminService templateAdminService;

    @Autowired
    private DynamicGraphQLService dynamicGraphQLService;

    @PostMapping
    public ResponseEntity<ChannelTemplate> createTemplate(@RequestBody ChannelTemplateDto dto) {
        ChannelTemplate newTemplate = templateAdminService.createTemplate(dto);
        return ResponseEntity.ok(newTemplate);
    }

    @PutMapping("/{templateName}")
    public ResponseEntity<ChannelTemplate> updateTemplate(@PathVariable String templateName, @RequestBody ChannelTemplateDto dto) {
        ChannelTemplate updatedTemplate = templateAdminService.updateTemplate(templateName, dto);
        return ResponseEntity.ok(updatedTemplate);
    }

    @GetMapping("/{templateName}")
    public ResponseEntity<ChannelTemplate> getTemplate(@PathVariable String templateName) {
        return ResponseEntity.ok(templateAdminService.getTemplate(templateName));
    }

    @GetMapping
    public ResponseEntity<List<ChannelTemplate>> getAllTemplates() {
        return ResponseEntity.ok(templateAdminService.getAllTemplates());
    }

    /**
     * Endpoint to generate the JSON payload preview shown in the UI.
     * It uses a dummy UCIC ID to fetch a sample structure.
     */
//    @GetMapping("/{templateName}/preview")
//    public ResponseEntity<Object> getTemplatePreview(@PathVariable String templateName) {
//        try {
//            Object previewData = dynamicGraphQLService.executeQuery(templateName, "DUMMY-PREVIEW-ID");
//            return ResponseEntity.ok(previewData);
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
}