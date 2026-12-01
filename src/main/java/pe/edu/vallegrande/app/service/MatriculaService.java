package pe.edu.vallegrande.app.service;

import pe.edu.vallegrande.app.model.Matricula;
import pe.edu.vallegrande.app.model.MatriculaRequest;
import java.util.List;
import java.util.Map;

/** Contrato: qué se puede hacer con matrículas. El código está en impl/MatriculaServiceImpl. */
public interface MatriculaService {
    List<Matricula> listar(boolean eliminadas);
    List<Map<String, Object>> porPromotor();
    Matricula registrar(MatriculaRequest datos);
    Matricula editar(Long id, MatriculaRequest datos);
    Matricula eliminar(Long id);
    Matricula restaurar(Long id);
}
