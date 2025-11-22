package proyecto290925.service;

import proyecto290925.model.Equipo;

import java.util.List;
import java.util.Optional;
public interface EquipoService {
    List<Equipo> listar();
    Optional<Equipo> obtener(Long id);
    Equipo crear(Equipo e);
    Equipo actualizar(Long id, Equipo e);
    void eliminar(Long id);
}