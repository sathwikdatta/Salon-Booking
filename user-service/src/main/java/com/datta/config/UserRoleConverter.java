package com.datta.config;

import com.datta.domain.UserRole;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Locale;

@Converter(autoApply = true)
public class UserRoleConverter implements AttributeConverter<UserRole, String> {

    @Override
    public String convertToDatabaseColumn(UserRole attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public UserRole convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return null;
        }

        return switch (dbData.trim().toUpperCase(Locale.ROOT)) {
            case "0", "CUSTOMER" -> UserRole.CUSTOMER;
            case "1", "ADMIN" -> UserRole.ADMIN;
            case "2", "SALON_OWNER", "SALONOWNER", "SALON-OWNER" -> UserRole.SALON_OWNER;
            default -> throw new IllegalArgumentException("Unknown user role: " + dbData);
        };
    }
}
