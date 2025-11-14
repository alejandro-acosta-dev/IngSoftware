package com.empresa.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.hibernate5.jakarta.Hibernate5JakartaModule;

public class JsonUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        // registrar el módulo de Hibernate (ignora proxies perezosos)
        mapper.registerModule(new Hibernate5JakartaModule());
    }

    public static String toJson(Object obj) {
        try {
            return mapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("Error al convertir a JSON", e);
        }
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Error al convertir desde JSON", e);
        }
    }
}