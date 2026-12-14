package com.example.gestionecole.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Public
                .requestMatchers("/css/**", "/js/**", "/webjars/**", "/images/**", "/favicon.ico", "/error").permitAll()
                .requestMatchers("/connexion", "/inscription").permitAll()
                // Réservé ADMIN : sections entières
                .requestMatchers("/filieres/**", "/matieres/**", "/utilisateurs/**").hasRole("ADMIN")
                // Réservé ADMIN : certaines actions
                .requestMatchers("/etudiants/nouveau", "/etudiants/*/modifier",
                                 "/etudiants/enregistrer", "/etudiants/*/supprimer",
                                 "/notes/*/supprimer").hasRole("ADMIN")
                // Le reste : être connecté suffit (ADMIN ou ENSEIGNANT)
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/connexion")
                .usernameParameter("email")
                .passwordParameter("motDePasse")
                .defaultSuccessUrl("/", true)
                .failureUrl("/connexion?erreur")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/deconnexion")
                .logoutSuccessUrl("/connexion?deconnexion")
                .permitAll()
            )
            .exceptionHandling(ex -> ex.accessDeniedPage("/acces-refuse"));

        return http.build();
    }
}
