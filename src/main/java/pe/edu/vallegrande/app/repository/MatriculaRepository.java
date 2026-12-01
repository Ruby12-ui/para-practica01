package pe.edu.vallegrande.app.repository;

import pe.edu.vallegrande.app.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.*;

/** Consultas de matrículas. */
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    /** Lista las activas. */
    List<Matricula> findByDeletedAtIsNullOrderById();
    /** Lista las eliminadas. */
    List<Matricula> findByDeletedAtIsNotNullOrderById();
    /** Matrículas activas de un estudiante. */
    List<Matricula> findByEstudianteAndDeletedAtIsNull(Estudiante estudiante);
    /** Matrículas que se eliminaron en el mismo instante que el estudiante. */
    List<Matricula> findByEstudianteAndDeletedAt(Estudiante estudiante, LocalDateTime deletedAt);
    /** Sirve para detectar una matrícula duplicada. */
    Optional<Matricula> findByEstudianteAndCarreraAndPeriodoAndDeletedAtIsNull(
            Estudiante estudiante, Carrera carrera, String periodo);

    /** Cuenta las matrículas activas de cada promotor (para comisiones). */
    @Query("select m.promotor.codigo as codigo, m.promotor.nombre as promotor, count(m) as matriculas "
            + "from Matricula m where m.deletedAt is null "
            + "group by m.promotor.codigo, m.promotor.nombre order by count(m) desc")
    List<Map<String, Object>> contarPorPromotor();
}
