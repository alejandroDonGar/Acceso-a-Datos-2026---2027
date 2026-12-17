package aula.juegos.seguridad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Seguridad de la API: HTTP Basic sin sesión (cada petición trae sus credenciales).
 * Leer es libre; crear y cambiar pide usuario; borrar, además, el rol ADMIN.
 */
@Configuration
public class SeguridadConfig {

    @Bean
    public PasswordEncoder codificador() {
        // TODO 1: Devuelve un BCryptPasswordEncoder: guarda hashes con sal y es lento a propósito.
        throw new UnsupportedOperationException("TODO 1 sin hacer");
    }

    @Bean
    public SecurityFilterChain cadenaDeSeguridad(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)   // sin sesión ni cookies, CSRF no aplica
                // TODO 2: Haz la API sin sesión (SessionCreationPolicy.STATELESS) y activa HTTP Basic con Customizer.withDefaults().
                .authorizeHttpRequests(peticiones -> peticiones
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
                        // TODO 3: Solo el rol ADMIN puede borrar: requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN").
                        .anyRequest().authenticated());
        return http.build();
    }
}
