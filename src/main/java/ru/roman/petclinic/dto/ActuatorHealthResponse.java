package ru.roman.petclinic.dto;

import java.util.List;

public record ActuatorHealthResponse(List<String> groups, String status) {}
