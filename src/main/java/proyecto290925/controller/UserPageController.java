package proyecto290925.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import proyecto290925.model.Usuario;
import proyecto290925.service.UsuarioService;

@Controller
public class UserPageController {

    private final UsuarioService usuarioService;
    
    public UserPageController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/bienvenida/{id}")
    public String bienvenidaUsuario(@PathVariable Long id, Model model) {

        Usuario usuario = usuarioService.buscarPorId(id);

        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("nombre", usuario.getNombre());
        model.addAttribute("usuario", usuario);

        return "bienvenida";  // Thymeleaf cargará bienvenida.html
    }
}

