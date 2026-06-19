package com.universite.config;

import com.universite.security.JwtFilter;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                // CORS avec la source configurée
                .cors(cors -> cors.configurationSource(corsConfigurationSource))

                // Désactive CSRF
                .csrf(csrf -> csrf.disable())

                // API REST sans session
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // Gestion des autorisations
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/uploads/**"
                        ).permitAll()

                        // Lecture publique pour débloquer le frontend (listes)
                        .requestMatchers(HttpMethod.GET, "/api/formations/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/filieres/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/etudiants/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/dashboard/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()

                        .requestMatchers("/api/filieres/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "RESPONSABLE_FORMATION"
                        )

                        .requestMatchers(HttpMethod.GET, "/api/cours/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "ETUDIANT"
                        )

                        .requestMatchers("/api/cours/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR"
                        )

                        .requestMatchers("/api/etudiants/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "RESPONSABLE_FORMATION"
                        )

                        .requestMatchers("/api/formations/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "RESPONSABLE_FORMATION",
                                "ENSEIGNANT_ASSOCIE"
                        )

                        .requestMatchers(HttpMethod.GET, "/api/communications/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "ENSEIGNANT_ASSOCIE",
                                "RESPONSABLE_FORMATION",
                                "TUTEUR",
                                "ETUDIANT"
                        )

                        .requestMatchers("/api/communications/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "PROFESSEUR",
                                "ENSEIGNANT_ASSOCIE",
                                "RESPONSABLE_FORMATION",
                                "TUTEUR"
                        )

                        .requestMatchers(HttpMethod.GET, "/api/administration/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "RESPONSABLE_FORMATION"
                        )

                        .requestMatchers("/api/administration/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers("/api/insertion/**")
                        .hasAnyAuthority(
                                "ADMIN",
                                "RESPONSABLE_FORMATION"
                        )

                        .anyRequest().authenticated()
                )

                // Filtre JWT
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config
    ) throws Exception {

        return config.getAuthenticationManager();
    }
}
