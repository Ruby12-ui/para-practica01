package pe.edu.vallegrande.app.service;

import pe.edu.vallegrande.app.model.Carrera;
import pe.edu.vallegrande.app.model.Curso;
import pe.edu.vallegrande.app.model.Profesor;
import pe.edu.vallegrande.app.model.Promotor;
import pe.edu.vallegrande.app.model.Sede;
import java.util.List;

/** Contrato: consultar los catálogos. El código está en impl/CatalogoServiceImpl. */
public interface CatalogoService {
    List<Sede> sedes();
    List<Promotor> promotores();
    List<Profesor> profesores();
    List<Carrera> carreras();
    List<Curso> cursos();
}
