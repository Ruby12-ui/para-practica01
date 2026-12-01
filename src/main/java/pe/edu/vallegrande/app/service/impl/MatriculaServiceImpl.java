package pe.edu.vallegrande.app.service.impl;

import pe.edu.vallegrande.app.service.MatriculaService;
import pe.edu.vallegrande.app.model.MatriculaRequest;
import pe.edu.vallegrande.app.model.*;
import pe.edu.vallegrande.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/** Reglas de negocio de las matrículas. */
@Service
@RequiredArgsConstructor
public class MatriculaServiceImpl implements MatriculaService {

    private final MatriculaRepository matriculas;
    private final EstudianteRepository estudiantes;
    private final CarreraRepository carreras;
    private final PromotorRepository promotores;
    private final SedeRepository sedes;

    /** Devuelve las matrículas activas o las eliminadas. */
    @Override
    public List<Matricula> listar(boolean eliminadas) {
        return eliminadas ? matriculas.findByDeletedAtIsNotNullOrderById()
                          : matriculas.findByDeletedAtIsNullOrderById();
    }

    /** Resumen de matrículas por promotor. */
    @Override
    public List<Map<String, Object>> porPromotor() {
        return matriculas.contarPorPromotor();
    }

    /** Crea una matrícula nueva. */
    @Override
    @Transactional
    public Matricula registrar(MatriculaRequest datos) {
        Matricula m = new Matricula();
        m.setFechaMatricula(LocalDateTime.now());
        completar(m, datos);
        return matriculas.save(m);
    }

    /** Cambia los datos de una matrícula activa. */
    @Override
    @Transactional
    public Matricula editar(Long id, MatriculaRequest datos) {
        Matricula m = buscar(id);
        if (m.getDeletedAt() != null) throw conflicto("La matrícula está eliminada");
        completar(m, datos);
        return matriculas.save(m);
    }

    /** Borrado lógico: solo marca la fecha en deleted_at. */
    @Override
    @Transactional
    public Matricula eliminar(Long id) {
        Matricula m = buscar(id);
        if (m.getDeletedAt() != null) throw conflicto("La matrícula ya está eliminada");
        m.setDeletedAt(LocalDateTime.now());
        return matriculas.save(m);
    }

    /** Reactiva la matrícula si no genera un duplicado. */
    @Override
    @Transactional
    public Matricula restaurar(Long id) {
        Matricula m = buscar(id);
        if (m.getDeletedAt() == null) throw conflicto("La matrícula ya está activa");
        if (m.getEstudiante().getDeletedAt() != null) throw conflicto("Primero restaure al estudiante");
        validarDuplicado(m.getEstudiante(), m.getCarrera(), m.getPeriodo(), id);
        m.setDeletedAt(null);
        m.setRestoredAt(LocalDateTime.now());
        return matriculas.save(m);
    }

    /** Comprueba que existan estudiante, carrera, promotor y sede, y los asigna. */
    private void completar(Matricula m, MatriculaRequest d) {
        Estudiante estudiante = estudiantes.findByDniAndDeletedAtIsNull(d.dni())
                .orElseThrow(() -> noExiste("No hay un estudiante activo con DNI " + d.dni()));
        Carrera carrera = carreras.findById(d.carreraId())
                .orElseThrow(() -> noExiste("No existe la carrera " + d.carreraId()));
        Promotor promotor = promotores.findByCodigo(d.codigoPromotor())
                .orElseThrow(() -> noExiste("No existe el promotor " + d.codigoPromotor()));
        Sede sede = sedes.findById(d.sedeId())
                .orElseThrow(() -> noExiste("No existe la sede " + d.sedeId()));

        validarDuplicado(estudiante, carrera, d.periodo(), m.getId());

        m.setEstudiante(estudiante);
        m.setCarrera(carrera);
        m.setPromotor(promotor);
        m.setSede(sede);
        m.setPeriodo(d.periodo());
    }

    /** Regla: un estudiante no se matricula dos veces en la misma carrera y periodo. */
    private void validarDuplicado(Estudiante e, Carrera c, String periodo, Long idActual) {
        matriculas.findByEstudianteAndCarreraAndPeriodoAndDeletedAtIsNull(e, c, periodo)
                .filter(o -> !o.getId().equals(idActual))
                .ifPresent(o -> { throw conflicto("El estudiante ya está matriculado en esa carrera y periodo"); });
    }

    /** Busca por id; si no existe responde error 404. */
    private Matricula buscar(Long id) {
        return matriculas.findById(id).orElseThrow(() -> noExiste("No existe la matrícula " + id));
    }

    /** Crea el error 404 (no encontrado). */
    private ResponseStatusException noExiste(String mensaje) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, mensaje);
    }

    /** Crea el error 409 (conflicto). */
    private ResponseStatusException conflicto(String mensaje) {
        return new ResponseStatusException(HttpStatus.CONFLICT, mensaje);
    }
}
