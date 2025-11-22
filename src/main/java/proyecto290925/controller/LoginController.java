package proyecto290925.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import proyecto290925.model.Usuario;
import proyecto290925.service.UsuarioService;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;

    @Autowired
    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Mostrar formulario (si lo conserva PageController, quita este GET)
    @GetMapping("/login")
    public String mostrarLogin() {
        return "Iniciar_sesion"; // o "login.html" según tu nombre
    }

    // Procesar login
    @PostMapping("/login")
    public String procesarLogin(
            @RequestParam("correo") String correo,
            @RequestParam("password") String password,
            Model model) {

        Usuario u = usuarioService.validarLogin(correo, password);  

        if (u == null) {
            model.addAttribute("error", "Correo o contraseña incorrectos.");
            System.out.println("Error regresando a la pagina de login");
            return "redirect:/login";
        }

        // Login OK → enviar al perfil (por ejemplo /usuario/{id} o /usuario/{correo} o /usuario/{nombre})
        // Aquí uso el id para evitar problemas con caracteres en nombre:
        System.out.println("Usuario encontrado, dirigiendose a la pagina DE BIENVENIDA");
        return "redirect:/bienvenida/" + u.getId();
    }
}
