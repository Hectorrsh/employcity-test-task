package ru.roman.petclinic.dto;

import java.util.List;

public record Owner(
        Integer id,
        String firstName,
        String lastName,
        String address,
        String city,
        String telephone,
        List<Object> pets
) {}
