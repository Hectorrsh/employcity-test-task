package ru.roman.petclinic.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ErrorResponse(
        String type,
        String title,
        Integer status,
        String detail,
        String timestamp,
        List<SchemaValidationError> schemaValidationErrors
) {}

// JsonIgnoreProperties делаю только потому что есть расхождение реализации с контрактом
