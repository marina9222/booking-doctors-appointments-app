package com.example.booking;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "booking.demo.password")
public class DemoPatientPasswordSetup implements ApplicationRunner {

    private final JdbcClient jdbc;
    private final String password;

    public DemoPatientPasswordSetup(
            JdbcClient jdbc,
            @Value("${booking.demo.password}") String password) {
        this.jdbc = jdbc;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (password.isBlank()) {
            throw new IllegalArgumentException("Choose a non-blank demo password");
        }

        String hash = PasswordEncoderFactories.createDelegatingPasswordEncoder()
            .encode(password);

        jdbc.sql("""
            UPDATE patients
            SET password_hash = :hash
            WHERE email = 'john.doe@example.com'
              AND password_hash IS NULL
            """)
            .param("hash", hash)
            .update();
    }
}