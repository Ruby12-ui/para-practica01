package pe.edu.vallegrande.app.service;

import pe.edu.vallegrande.app.model.Estudiante;
import java.util.List;

/** Contrato: qué se puede hacer con estudiantes. El código está en impl/EstudianteServiceImpl. */
public interface EstudianteService {
    List<Estudiante> listar(boolean eliminados);
    Estudiante buscar(Long id);
    Estudiante registrar(Estudiante nuevo);
    Estudiante editar(Long id, Estudiante datos);
    Estudiante eliminar(Long id);
    Estudiante restaurar(Long id);
}
