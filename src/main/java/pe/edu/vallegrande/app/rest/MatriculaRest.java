package pe.edu.vallegrande.app.rest;

import pe.edu.vallegrande.app.model.Matricula;
import pe.edu.vallegrande.app.model.MatriculaRequest;
import pe.edu.vallegrande.app.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/** Rutas de la API para matrículas (/api/matriculas). */
@RestController
@RequestMapping("/api/matriculas")
@RequiredArgsConstructor
public class MatriculaRest {

    private final MatriculaService service;

    /** GET: lista activas. Con ?eliminadas=true lista las eliminadas. */
    @GetMapping
    public List<Matricula> listar(@RequestParam(name = "eliminadas", defaultValue = "false") boolean eliminadas) {
        return service.listar(eliminadas);
    }

    /** POST: matricula a un estudiante. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Matricula registrar(@Valid @RequestBody MatriculaRequest datos) {
        return service.registrar(datos);
    }

    /** PUT /{id}: edita. */
    @PutMapping("/{id}")
    public Matricula editar(@PathVariable("id") Long id, @Valid @RequestBody MatriculaRequest datos) {
        return service.editar(id, datos);
    }

    /** DELETE /{id}: eliminación lógica. */
    @DeleteMapping("/{id}")
    public Matricula eliminar(@PathVariable("id") Long id) {
        return service.eliminar(id);
    }

    /** PATCH /{id}/restaurar: restaura. */
    @PatchMapping("/{id}/restaurar")
    public Matricula restaurar(@PathVariable("id") Long id) {
        return service.restaurar(id);
    }

    /** GET /por-promotor: matrículas por vendedor. */
    @GetMapping("/por-promotor")
    public List<Map<String, Object>> porPromotor() {
        return service.porPromotor();
    }
}
