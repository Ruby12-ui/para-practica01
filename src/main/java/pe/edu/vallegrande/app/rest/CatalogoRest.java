package pe.edu.vallegrande.app.rest;

import pe.edu.vallegrande.app.model.*;
import pe.edu.vallegrande.app.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Rutas de solo consulta (/api/catalogos): sirven para saber qué ids y códigos usar. */
@RestController
@RequestMapping("/api/catalogos")
@RequiredArgsConstructor
public class CatalogoRest {

    private final CatalogoService service;

    /** GET /sedes */
    @GetMapping("/sedes")
    public List<Sede> sedes() { return service.sedes(); }

    /** GET /promotores */
    @GetMapping("/promotores")
    public List<Promotor> promotores() { return service.promotores(); }

    /** GET /profesores */
    @GetMapping("/profesores")
    public List<Profesor> profesores() { return service.profesores(); }

    /** GET /carreras */
    @GetMapping("/carreras")
    public List<Carrera> carreras() { return service.carreras(); }

    /** GET /cursos */
    @GetMapping("/cursos")
    public List<Curso> cursos() { return service.cursos(); }
}
