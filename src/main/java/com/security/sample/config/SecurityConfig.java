package com.security.sample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                    // We use .requestMatchers() to define security rules for specific URL patterns.
                    // By chaining .permitAll() here, we are explicitly telling Spring Security
                    // to allow any request (GET, POST, etc.) to "/api/auth/**" without checking for authentication.
                    // This rule is processed before the more general "anyRequest().authenticated()" rule.
                    // A common mistake for beginners is to forget to whitelist public endpoints. If this line is
                    // removed, the "authenticated()" rule would apply to ALL requests, causing our
                    // public registration endpoint to incorrectly return a 401 Unauthorized error.
                    auth.requestMatchers(
                        "/api/auth/**",
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/api-docs/**",
                        "/v3/api-docs/**"
                    ).permitAll();
                    auth.anyRequest().authenticated();
                })
                .httpBasic(withDefaults());
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
