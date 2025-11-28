package com.example.socialnetwork.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.springframework.context.i18n.LocaleContextHolder;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class LocalizedDateSerializer extends JsonSerializer<LocalDateTime> {

    @Override
    public void serialize(LocalDateTime value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        // 1. Récupérer la langue de la requête (fr, en, etc.)
        Locale locale = LocaleContextHolder.getLocale();

        // 2. Choisir le format
        if (locale.getLanguage().equals("fr")) {
            // Format Français : JJ/MM/AAAA HH:mm
            gen.writeString(value.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        } else {
            // Format par défaut (ISO 8601) pour l'anglais ou autres
            gen.writeString(value.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        }
    }
}