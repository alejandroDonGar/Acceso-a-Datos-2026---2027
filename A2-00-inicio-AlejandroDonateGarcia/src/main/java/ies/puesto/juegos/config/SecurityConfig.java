package ies.puesto.juegos.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ies.puesto.juegos.service.UsuarioDetailsService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder codificador() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(UsuarioDetailsService usuarios, PasswordEncoder codificador) {
        var proveedor = new DaoAuthenticationProvider(usuarios);
        proveedor.setPasswordEncoder(codificador);
        return new ProviderManager(proveedor);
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