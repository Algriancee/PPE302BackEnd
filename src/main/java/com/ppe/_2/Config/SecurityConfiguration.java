package com.ppe._2.Config;

import jakarta.servlet.Filter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.config.Customizer;

import static org.springframework.http.HttpMethod.POST;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    //private final AuthenticationManager authenticationManager;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())// ✅ nouvelle syntaxe
                /*.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers(POST,"/api/v1/auth/register").permitAll()
                        .requestMatchers(POST,"/Joueurs").permitAll()
                        .requestMatchers(POST,"/api/v1/auth/authenticate").permitAll()
                        .requestMatchers(HttpMethod.GET, "/Joueurs/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/Joueurs").permitAll()
                        .requestMatchers(HttpMethod.GET, "/ProfilJoueurs/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/ProfilJoueurs").permitAll()
                        .requestMatchers(HttpMethod.GET, "/Medias/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/Medias").permitAll()
                        .requestMatchers("/Medias/**").authenticated()
                        .anyRequest().authenticated()
                )*/
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers("/api/v1/auth/activation").permitAll()
                        .requestMatchers(POST,"/api/v1/auth/authenticate").permitAll()
                        .requestMatchers("/ws/**").permitAll()        // ← ajouter
                        .requestMatchers("/user/**").permitAll()      // ← ajouter
                        .requestMatchers("/messages/**").permitAll()  // ← ajouter
                        .anyRequest().permitAll() // donner accès à toutes les routes

                )
                .sessionManagement(sess -> sess
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:4200"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}
