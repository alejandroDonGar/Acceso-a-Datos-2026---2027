package aula.juegos.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Contrato OpenAPI con el esquema de seguridad HTTP Basic: Swagger UI muestra el botón «Authorize». */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pixelPlayOpenApi() {
        OpenAPI api = new OpenAPI().info(new Info()
                .title("PIXEL PLAY · API de juegos")
                .version("1.0")
                .description("Leer es libre; crear y cambiar pide usuario; borrar, el rol ADMIN."));
        // TODO 6: Declara el esquema "basic" (SecurityScheme.Type.HTTP con scheme "basic") y pídelo en todas las operaciones con addSecurityItem.
        return api;
    }
}
