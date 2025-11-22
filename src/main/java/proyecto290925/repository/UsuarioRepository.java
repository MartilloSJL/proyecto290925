package proyecto290925.repository;

import org.springframework.stereotype.Repository;
import proyecto290925.model.Usuario;

import java.util.*;

@Repository
public class UsuarioRepository {

    private final Map<Long, Usuario> usuarios = new HashMap<>();

    public Usuario save(Usuario usuario) {
        usuarios.put(usuario.getId(), usuario);
        return usuario;
    }

    public Optional<Usuario> findById(Long id) {
        return Optional.ofNullable(usuarios.get(id));
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return usuarios.values()
                .stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst();
    }

    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios.values());
    }
}
