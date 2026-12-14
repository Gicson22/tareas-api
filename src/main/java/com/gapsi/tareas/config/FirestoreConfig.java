package com.gapsi.tareas.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.FirestoreOptions;
import java.io.FileInputStream;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FirestoreConfig {

    @Value("${google.cloud.credentials.path:}")
    private String rutaCredenciales;

    @Bean
    public Firestore firestore() throws IOException {
        FirestoreOptions.Builder builder = FirestoreOptions.newBuilder();

        if (rutaCredenciales != null && !rutaCredenciales.isBlank()) {
            try (FileInputStream archivo = new FileInputStream(rutaCredenciales.trim())) {
                builder.setCredentials(GoogleCredentials.fromStream(archivo));
            }
        } else {
            builder.setCredentials(GoogleCredentials.getApplicationDefault());
        }

        return builder.build().getService();
    }
}