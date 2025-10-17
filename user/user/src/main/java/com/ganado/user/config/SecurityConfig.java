package com.ganado.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Deshabilita CSRF para evitar errores en peticiones POST
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Permite TODAS las peticiones
                )
                .httpBasic(basic -> basic.disable()) // Desactiva autenticación básica
                .formLogin(form -> form.disable()); // Desactiva login por formulario

        return http.build();
    }
}
