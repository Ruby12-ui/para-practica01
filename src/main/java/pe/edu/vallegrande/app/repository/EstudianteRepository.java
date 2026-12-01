package pe.edu.vallegrande.app.repository;

import pe.edu.vallegrande.app.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.*;

/** Consultas de estudiantes. Spring arma el SQL a partir del nombre del método. */
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    /** Lista los activos. */
    List<Estudiante> findByDeletedAtIsNullOrderById();
    /** Lista los eliminados. */
    List<Estudiante> findByDeletedAtIsNotNullOrderById();
    /** Busca un estudiante activo por DNI. */
    Optional<Estudiante> findByDniAndDeletedAtIsNull(String dni);
    /** Busca un estudiante activo por correo. */
    Optional<Estudiante> findByEmailAndDeletedAtIsNull(String email);
}
