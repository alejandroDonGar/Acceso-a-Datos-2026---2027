package aula.tareas.entity;

/**
 * Elemento {@code <tarea>} del documento data/tarea.xml.
 *
 * @author AlejandroDonGar
 */
public class TareaEntityXml {
    private Long idTarea;
    private String nombreTarea;

    public TareaEntityXml() {}

    public TareaEntityXml(Long idTarea, String nombreTarea) {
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
