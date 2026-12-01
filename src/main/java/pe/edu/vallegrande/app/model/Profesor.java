package pe.edu.vallegrande.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/** Tabla profesor: puede dictar uno o muchos cursos. */
@Entity
@Table(name = "profesor")
@Getter @Setter
public class Profesor extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String nombre;
}
