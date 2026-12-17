package ies.puesto.juegos.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder codificador() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public UserDetailsService usuarioTemporal(PasswordEncoder codificador) {
        return new InMemoryUserDetailsManager(User.withUsername("user")
                .password(codificador.encode("temporal123")).roles("TEMPORAL").build());
    }
    @Bean
    public SecurityFilterChain cadenaDeSeguridad(HttpSecurity http) throws Exception {
        http
                // CSRF se mantiene activo. Esta fase solo permite lecturas.
                .formLogin(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .requestCache(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(p -> p
                        .dispatcherTypeMatchers(DispatcherType.ERROR).denyAll()
                        .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs", "/v3/api-docs/**").permitAll() // 'permitAll()' Todas las paginas que sigan este patron estan permitidas. 'denyAll()' -> se bloequan todas las paginas que sigan el patron
                        .requestMatchers(HttpMethod.GET, "/api/juegos", "/api/juegos/*", "/api/juegos/*/resenas", "/api/juegos/*/resenas/*").authenticated() // 'authenticated()' -> Todas las url que sigan este patron pediran autenticacion
                        .anyRequest().denyAll()); // Por lo general todas las peticiones y urls estan bloqueadas. Para desbloquear 'x' pagina se usa el 'requestMatchers'
        return http.build();
    }
}