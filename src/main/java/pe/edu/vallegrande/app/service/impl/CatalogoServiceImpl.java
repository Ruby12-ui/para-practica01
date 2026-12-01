package pe.edu.vallegrande.app.service.impl;

import pe.edu.vallegrande.app.model.*;
import pe.edu.vallegrande.app.repository.*;
import pe.edu.vallegrande.app.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/** Devuelve las listas de sedes, promotores, profesores, carreras y cursos. */
@Service
@RequiredArgsConstructor
public class CatalogoServiceImpl implements CatalogoService {

    private final SedeRepository sedes;
    private final PromotorRepository promotores;
    private final ProfesorRepository profesores;
    private final CarreraRepository carreras;
    private final CursoRepository cursos;

    /** Lista todos los registros de sedes. */
    @Override
    public List<Sede> sedes() { return sedes.findAll(); }

    /** Lista todos los registros de promotores. */
    @Override
    public List<Promotor> promotores() { return promotores.findAll(); }

    /** Lista todos los registros de profesores. */
    @Override
    public List<Profesor> profesores() { return profesores.findAll(); }

    /** Lista todos los registros de carreras. */
    @Override
    public List<Carrera> carreras() { return carreras.findAll(); }

    /** Lista todos los registros de cursos. */
    @Override
    public List<Curso> cursos() { return cursos.findAll(); }
}
