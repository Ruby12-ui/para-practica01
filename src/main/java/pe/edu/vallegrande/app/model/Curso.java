package pe.edu.vallegrande.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/** Tabla curso: pertenece a una carrera y lo dicta un profesor. */
@Entity
@Table(name = "curso")
@Getter @Setter
public class Curso extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String nombre;

    @ManyToOne @JoinColumn(name = "carrera_id")
    private Carrera carrera;   // una carrera tiene varios cursos

    @ManyToOne @JoinColumn(name = "profesor_id")
    private Profesor profesor; // un profesor puede dictar varios cursos
}
