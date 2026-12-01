package pe.edu.vallegrande.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/** Tabla maestra estudiante. Las anotaciones @NotBlank, @Pattern, etc. validan los datos. */
@Entity
@Table(name = "estudiante")
@Getter @Setter
public class Estudiante extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
    private String dni;

    @NotBlank(message = "Los nombres son obligatorios") @Size(max = 80)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios") @Size(max = 80)
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio") @Email(message = "Correo no válido") @Size(max = 120)
    private String email;

    @Size(max = 15)
    private String telefono;
}
