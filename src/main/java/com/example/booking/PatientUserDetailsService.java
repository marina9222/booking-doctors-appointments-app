package com.example.booking;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PatientUserDetailsService implements UserDetailsService {

    private final JdbcClient jdbc;

    public PatientUserDetailsService(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        return jdbc.sql("""
            SELECT email, password_hash
            FROM patients
            WHERE email = :email
              AND password_hash IS NOT NULL
            """)
            .param("email", email)
            .query((row, rowNumber) -> User.withUsername(row.getString("email"))
                .password(row.getString("password_hash"))
                .roles("PATIENT")
                .build())
            .optional()
            .orElseThrow(() -> new UsernameNotFoundException("Patient account not found"));
    }
}