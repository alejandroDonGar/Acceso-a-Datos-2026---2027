package aula.tareas.entity;

/**
 * Fila del fichero CSV (columnas id y titulo).
 *
 * @author AlejandroDonGar
 */
public class TareaEntityCsv {
    private Long idTarea;
    private String nombreTarea;

    // Para las coleciones se usan los equals, por eso es 'class'.
    public TareaEntityCsv() {}

    public TareaEntityCsv(Long idTarea, String nombreTarea) {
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
