package com.uade.tpo.demo.controllers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;

import com.uade.tpo.demo.entity.Role;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;
import static org.springframework.http.HttpMethod.*;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        private final JwtAuthenticationFilter jwtAuthFilter;
        private final AuthenticationProvider authenticationProvider;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(AbstractHttpConfigurer::disable)//a que endpoints quiero que tengan acceso
                                .authorizeHttpRequests(req -> req
                                                
                                                .requestMatchers("/users/**").hasAnyRole("USER", "ADMIN")
                                                .requestMatchers(HttpMethod.POST, "/product/**").hasAuthority("SELLER")
                                                .requestMatchers(HttpMethod.POST, "/categories/**").hasAuthority("ADMIN")
                                                .requestMatchers(HttpMethod.PUT, "/product/**").hasRole("SELLER")
                                                .requestMatchers(HttpMethod.PUT, "/categories/**").hasRole("ADMIN")
                                                .requestMatchers(HttpMethod.DELETE, "/product/**").hasAnyRole("SELLER", "ADMIN")
                                                .requestMatchers(HttpMethod.DELETE, "/categories/**").hasRole("ADMIN")
                                                .requestMatchers(HttpMethod.GET, "/orders/**").hasAnyRole("USER", "ADMIN", "SELLER")
                                                .requestMatchers("/error/**").permitAll()
                                                .requestMatchers(HttpMethod.GET, "/product/**").permitAll()
                                                .requestMatchers(HttpMethod.GET, "/categories/**").permitAll()
                                                .requestMatchers("/api/v1/auth/**").permitAll() //a esas rutas, permitiles todo
                                                .anyRequest()
                                                .authenticated())
                                .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
                                .authenticationProvider(authenticationProvider) //Valida los usuarios
                                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }
}