package ru.otus.crm.dto;

import java.util.Arrays;
import java.util.List;

public record ClientForm(String name, String street, String phones) {
    public List<String> phoneList() {
        if (phones == null || phones.isBlank()) {
            return List.of();
        }
        return Arrays.stream(phones.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }
}
