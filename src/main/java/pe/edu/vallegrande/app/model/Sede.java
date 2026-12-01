package pe.edu.vallegrande.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/** Tabla sede: local físico donde se matricula el alumno. */
@Entity
@Table(name = "sede")
@Getter @Setter
public class Sede extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String nombre;
    private String ciudad;
}
