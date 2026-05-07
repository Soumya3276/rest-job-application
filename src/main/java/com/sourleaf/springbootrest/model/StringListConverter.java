package com.sourleaf.springbootrest.model;

import jakarta.persistence.AttributeConverter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringListConverter implements AttributeConverter<List<String>,String> {
    public String convertToDatabaseColumn(List<String> list) {
        return String.join(",",list);
    }

    public List<String> convertToEntityAttribute(String joined) {
        return new ArrayList<>(Arrays.asList(joined.split(",")));
    }
}
