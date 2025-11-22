package proyecto290925.service;

import org.springframework.stereotype.Service;
import proyecto290925.model.Torneo;
import proyecto290925.repository.InMemoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TorneoServiceImpl implements TorneoService {

    private final InMemoryRepository<Torneo> repo = new InMemoryRepository<>();

    public TorneoServiceImpl() {
        Torneo t1 = new Torneo(1L, "Interligas 2025", "Lima",
                "2025-11-01", "2025-12-31", "Mayores");
        repo.save(1L, t1);
    }

    @Override
    public List<Torneo> listar() { return repo.findAll(); }

    @Override
    public Optional<Torneo> obtener(Long id) { return repo.findById(id); }

    @Override
    public Torneo crear(Torneo t) { return repo.saveNew(t); }

    @Override
    public Torneo actualizar(Long id, Torneo t) {
        t.setId(id);
        return repo.save(id, t);
    }

    @Override
    public void eliminar(Long id) { repo.delete(id); }
}
