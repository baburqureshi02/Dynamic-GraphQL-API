package com.consumer.consumerApi.service;

import com.consumer.consumerApi.dto.ChannelTemplateDto;
import com.consumer.consumerApi.entity.ChannelTemplate;
import com.consumer.consumerApi.repository.ChannelTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TemplateAdminService {

    @Autowired
    private ChannelTemplateRepository templateRepository;

    @Transactional
    public ChannelTemplate createTemplate(ChannelTemplateDto dto) {
        if (templateRepository.existsById(dto.getTemplateName())) {
            throw new IllegalArgumentException("Template with name '" + dto.getTemplateName() + "' already exists.");
        }
        ChannelTemplate template = new ChannelTemplate();
        template.setTemplateName(dto.getTemplateName());
        template.setSelectedFields(String.join(",", dto.getSelectedFields()));
        template.setRequestFields(String.join(",", dto.getRequestFields()));
        template.setActive(dto.isActive());
        template.setVersion(1);
        return templateRepository.save(template);
    }

    @Transactional
    public ChannelTemplate updateTemplate(String templateName, ChannelTemplateDto dto) {
        ChannelTemplate existingTemplate = templateRepository.findById(templateName)
                .orElseThrow(() -> new RuntimeException("Template not found: " + templateName));


        existingTemplate.setSelectedFields(String.join(",", dto.getSelectedFields()));
        existingTemplate.setActive(dto.isActive());
        existingTemplate.setVersion(existingTemplate.getVersion() + 1);

        return templateRepository.save(existingTemplate);
    }

    public ChannelTemplate getTemplate(String templateName) {
        return templateRepository.findById(templateName)
                .orElseThrow(() -> new RuntimeException("Template not found: " + templateName));
    }

    public List<ChannelTemplate> getAllTemplates() {
        return templateRepository.findAll();
    }
}