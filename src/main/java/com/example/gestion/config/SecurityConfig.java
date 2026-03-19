package com.example.gestion.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.gestion.security.JwtAuthenticationFilter;
import com.example.gestion.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final JwtAuthenticationFilter jwtAuthFilter;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService,
                          PasswordEncoder passwordEncoder,
                          JwtAuthenticationFilter jwtAuthFilter) {
        this.customUserDetailsService = customUserDetailsService;
        this.passwordEncoder = passwordEncoder;
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .formLogin(AbstractHttpConfigurer::disable)
            .logout(AbstractHttpConfigurer::disable)
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/api/auth/**").permitAll()
            	    .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()

            	    // SOLO ADMINISTRADOR
            	    .requestMatchers("/api/reportes/**").hasRole("ADMINISTRADOR")
            	    .requestMatchers("/api/usuarios/**").hasRole("ADMINISTRADOR")

            	    // ADMIN + ALMACENERO
            	    .requestMatchers("/api/compras/**", "/api/detalle-compras/**")
            	        .hasAnyRole("ADMINISTRADOR", "ALMACENERO")

            	    .requestMatchers("/api/inventario/**", "/api/transferencias/**", "/api/detalle-transferencias/**")
            	        .hasAnyRole("ADMINISTRADOR", "ALMACENERO")

            	    // ADMIN + VENDEDOR
            	    .requestMatchers("/api/ventas/**", "/api/detalle-ventas/**", "/api/clientes/**")
            	        .hasAnyRole("ADMINISTRADOR", "VENDEDOR")

            	    // TODOS autenticados
            	    .requestMatchers("/api/productos/**", "/api/categorias/**", "/api/marcas/**",
            	                     "/api/proveedores/**", "/api/sucursales/**")
            	        .authenticated()

            	    .anyRequest().authenticated()
            	)
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
}