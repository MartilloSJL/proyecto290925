package proyecto290925.service;

import org.springframework.stereotype.Service;
import proyecto290925.model.Equipo;
import proyecto290925.repository.InMemoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoServiceImpl implements EquipoService {

    private final InMemoryRepository<Equipo> repo = new InMemoryRepository<>();

    public EquipoServiceImpl() {
        Equipo e1 = new Equipo(1L, "Alianza Lima", "Lima", "https://vectorseek.com/wp-content/uploads/2023/03/Alianza-Lima-Logo-Vector.jpg");
        Equipo e2 = new Equipo(2L, "Universitario", "Lima", "https://i.pinimg.com/originals/45/6c/65/456c657320b20f0117ca8ffcf4327d80.png");
        repo.save(1L, e1);
        repo.save(2L, e2);
    }

    @Override
    public List<Equipo> listar() { return repo.findAll(); }

    @Override
    public Optional<Equipo> obtener(Long id) { return repo.findById(id); }

    @Override
    public Equipo crear(Equipo e) { return repo.saveNew(e); }

    @Override
    public Equipo actualizar(Long id, Equipo e) {
        e.setId(id);
        return repo.save(id, e);
    }

    @Override
    public void eliminar(Long id) { repo.delete(id); }
}
