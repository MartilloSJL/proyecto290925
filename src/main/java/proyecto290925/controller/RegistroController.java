package proyecto290925.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import proyecto290925.model.Usuario;
import proyecto290925.service.UsuarioService;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registro")
    public String registrar(@ModelAttribute Usuario usuario, Model model) {
        try {
            Usuario registrado = usuarioService.registrar(usuario);

            // Mensaje en terminal
            System.out.println("Nuevo usuario registrado:123    ");
            System.out.println("ID: " + registrado.getId());
            System.out.println("Correo: " + registrado.getCorreo());
            System.out.println("Nombre: " + registrado.getNombre());
            System.out.println("Apellido: " + registrado.getApellido());
            System.out.println("Contraseña: " + registrado.getPassword());

            // Enviar datos a la página
            model.addAttribute("usuario", registrado);

            return "bienvenida"; // Redirige a bienvenida.html

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "Registrarse"; // Formulario de registro
        }
    }
}
