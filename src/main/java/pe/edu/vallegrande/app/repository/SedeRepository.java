package pe.edu.vallegrande.app.repository;

import pe.edu.vallegrande.app.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.*;

/** Acceso a la tabla de sedes. JpaRepository ya trae guardar, buscar y listar. */
public interface SedeRepository extends JpaRepository<Sede, Long> {

}
