package proyecto290925.service;

import org.springframework.stereotype.Service;
import proyecto290925.model.Usuario;
import proyecto290925.repository.UserRepository;
import proyecto290925.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UsuarioService {

    // Almacenamiento en memoria (demo)
    private final List<Usuario> usuarios = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Guardar usuario (registro)
public Usuario save(Usuario usuario) {
    usuario.setId(idGenerator.getAndIncrement());
    return usuarioRepository.save(usuario);
}
public Usuario buscarPorId(Long id) {
    return usuarioRepository.findById(id).orElse(null);
}
public Usuario findByCorreo(String correo) {
    return usuarioRepository.findByCorreo(correo).orElse(null);
}
public Usuario registrar(Usuario usuario) {

    if (findByCorreo(usuario.getCorreo()) != null) {
        throw new RuntimeException("El correo ya está registrado.");
    }

    return save(usuario);
}
    // Validar login: correo + password
public Usuario validarLogin(String correo, String password) {
    return usuarioRepository.findByCorreo(correo)
            .filter(u -> u.getPassword().equals(password))
            .orElse(null);
}
    // Opcional: listar todos (útil para debug)
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }
}
