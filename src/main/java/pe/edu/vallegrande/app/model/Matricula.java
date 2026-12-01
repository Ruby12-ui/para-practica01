package pe.edu.vallegrande.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

/** Tabla matrícula: une estudiante, carrera, promotor, sede y periodo. */
@Entity
@Table(name = "matricula")
@Getter @Setter
public class Matricula extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    @ManyToOne(optional = false) @JoinColumn(name = "carrera_id")
    private Carrera carrera;

    @ManyToOne(optional = false) @JoinColumn(name = "promotor_id")
    private Promotor promotor;

    @ManyToOne(optional = false) @JoinColumn(name = "sede_id")
    private Sede sede;

    private String periodo;

    @Column(name = "fecha_matricula")
    private LocalDateTime fechaMatricula;
}
