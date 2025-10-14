package com.dsbd.project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Classe di configurazione principale per Spring Security.
 * Utilizza l'approccio moderno basato su SecurityFilterChain e Bean.
 * NON estende WebSecurityConfigurerAdapter (soluzione all'errore del log).
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig {

    // Utilizzo l'Iniezione tramite Costruttore (la miglior pratica)
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService customUserDetailsService;

    /**
     * Costruttore per iniettare l'istanza di JwtAuthenticationFilter creata da Spring.
     */
    public WebSecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter, CustomUserDetailsService customUserDetailsService) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.customUserDetailsService = customUserDetailsService;
    }

    /**
     * Bean per definire l'encoder delle password (necessario per salvare gli hash nel DB).
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Bean per esporre l'AuthenticationManager, utilizzato nel controller di login.
     */
    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(authenticationProvider());
    }

    /**
     * Definisce la catena di filtri di sicurezza (SecurityFilterChain).
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors().and() // Abilita CORS (necessario per le chiamate da frontend diversi dal backend)
                .csrf().disable() // Disabilita CSRF (comune nelle API REST stateless)
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) // Non usa sessioni HTTP
                .and()
                .authorizeRequests()

                // --- ENDPOINT PUBBLICI / AUTH ---
                // /register e /login sono accessibili a tutti
                .antMatchers(HttpMethod.POST, "/register", "/login").permitAll()
                // /trips in GET è pubblico per visualizzare le corse
                .antMatchers(HttpMethod.GET, "/trips").permitAll()
                // Permette l'accesso agli endpoint di Swagger UI e documentazione API
                .antMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                // --- ENDPOINT UTENTE (AUTENTICATO) ---
                // Accesso al profilo e sottopercorsi
                .antMatchers("/me", "/me/**").hasAnyRole("USER", "ADMIN")
                // Acquisto corsa
                .antMatchers(HttpMethod.POST, "/trips/{tripId}/buy").hasAnyRole("USER", "ADMIN")

                // --- ENDPOINT ADMIN ---
                // Creazione corsa (richiede SOLO ADMIN)
                .antMatchers(HttpMethod.POST, "/trips").hasRole("ADMIN")

                // --- Regola catch-all ---
                // Qualsiasi altra richiesta deve essere autenticata
                .anyRequest().authenticated()
                .and()

                // Aggiunge il filtro JWT per validare il token prima del filtro standard di Spring Security
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
}