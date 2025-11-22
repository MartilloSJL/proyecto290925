package proyecto290925.service;

import proyecto290925.model.Torneo;
import java.util.List;
import java.util.Optional;

public interface TorneoService {

    List<Torneo> listar();
    Optional<Torneo> obtener(Long id);
    Torneo crear(Torneo t);
    Torneo actualizar(Long id, Torneo t);
    void eliminar(Long id);
}
