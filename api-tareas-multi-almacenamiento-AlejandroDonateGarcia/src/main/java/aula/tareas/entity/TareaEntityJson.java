package aula.tareas.entity;

import com.fasterxml.jackson.annotation.JsonAlias;

// Diferencia entre cuando usar record o cuando usar class.
// Según el profe dependiendo de como se vaya buscar la informacion. Si se usan coloeciones que requieran de Equals por ejemplo se usa class.
// Expandir en eso.
/**
 * Clase TareaEntityJson.
 * Una tarea tal como se guarda en JSON.
 *
 * @author AlejandroDonGar
 */
public class TareaEntityJson {
    // @JsonAlias permite leer también un JSON que use "id" y "titulo"
    @JsonAlias("id")
    private Long idTarea;
    @JsonAlias("titulo")
    private String nombreTarea;

    // Jackson necesita el constructor vacío para crear el objeto y luego usa los setters
    public TareaEntityJson() {}

    public TareaEntityJson(Long idTarea, String nombreTarea) {
        this.idTarea = idTarea;
        this.nombreTarea = nombreTarea;
    }

    public Long getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(Long idTarea) {
        this.idTarea = idTarea;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }
}
