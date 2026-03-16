package com.formation.projet.vente_voitures.security;

import com.formation.projet.vente_voitures.service.UserDetailsAuthService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final UserDetailsAuthService userDetailsAuthService;

    public SecurityConfig(JwtFilter jwtFilter, UserDetailsAuthService userDetailsAuthService) {
        this.jwtFilter = jwtFilter;
        this.userDetailsAuthService = userDetailsAuthService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // ── CORS ──────────────────────────────────────────────────
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("http://localhost:4200"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowCredentials(true);
        config.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    // ── SECURITY FILTER CHAIN ─────────────────────────────────
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth

                        // Public
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/marques/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/modeles/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/marque-modeles/**").permitAll()

                        // Client
                        .requestMatchers("/achats/**").hasRole("CLIENT")
                        .requestMatchers("/clients/**").hasRole("CLIENT")

                        // Manager
                        .requestMatchers(HttpMethod.GET, "/stock-voitures/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST,   "/stock-voitures/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT,    "/stock-voitures/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/stock-voitures/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST,   "/marques/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT,    "/marques/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/marques/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST,   "/modeles/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT,    "/modeles/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/modeles/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST,   "/marque-modeles/**").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers(HttpMethod.PUT,    "/marque-modeles/**").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/marque-modeles/**").hasAnyRole("MANAGER", "ADMIN")

                        // Admin
                        .requestMatchers("/utilisateurs/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}