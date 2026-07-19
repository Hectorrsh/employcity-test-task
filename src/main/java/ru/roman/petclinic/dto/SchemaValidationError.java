package ru.roman.petclinic.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SchemaValidationError(String message, Map<String, Object> additionalProperties) {}

// JsonIgnoreProperties делаю только потому что есть расхождение реализации с контрактом
