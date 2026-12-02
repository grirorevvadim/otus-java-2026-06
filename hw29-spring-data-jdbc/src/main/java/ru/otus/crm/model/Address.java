package ru.otus.crm.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "address")
public record Address(@Id Long id, String street) {
    public Address(String street) {
        this(null, street);
    }

    public Address withId(Long id) {
        return new Address(id, street);
    }
}
