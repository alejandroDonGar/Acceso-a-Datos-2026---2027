package aula.tareas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA de la tabla tareas_orm. Los atributos se llaman distinto que las
 * columnas, por eso cada uno lleva su {@code @Column(name = ...)}.
 *
 * @author AlejandroDonGar
 */
@Entity
@Table(name = "tareas_orm")
public class TareaEntityOrm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // el id lo pone SQLite (AUTOINCREMENT)
    @Column(name = "id")
    private Long idTarea;

    @Column(name = "titulo", nullable = false)
    private String nombreTarea;

    // JPA crea las entidades con el constructor vacío al leerlas de la tabla
    protected TareaEntityOrm() {}

    public TareaEntityOrm(Long idTarea, String nombreTarea) {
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
