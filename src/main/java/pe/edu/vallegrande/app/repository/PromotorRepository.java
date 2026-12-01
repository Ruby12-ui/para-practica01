package pe.edu.vallegrande.app.repository;

import pe.edu.vallegrande.app.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.*;

/** Acceso a la tabla promotor. */
public interface PromotorRepository extends JpaRepository<Promotor, Long> {
    /** Busca un promotor por su código, por ejemplo PR001. */
    Optional<Promotor> findByCodigo(String codigo);
}
