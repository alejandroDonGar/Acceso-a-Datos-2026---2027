package aula.juegos.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Datos que el cliente envía para escribir una reseña. */
public record ResenaRequest(
        // Expresión regular: un «gamertag» de 3 a 20 caracteres con letras sin tilde, números o _
        @NotBlank
        @Pattern(regexp = "^[A-Za-z0-9_]{3,20}$",
                 message = "debe tener de 3 a 20 caracteres: letras sin tilde, números o _")
        String autor,
        @Min(1) @Max(5) int puntuacion,
        @Size(max = 280) String comentario) {
}
