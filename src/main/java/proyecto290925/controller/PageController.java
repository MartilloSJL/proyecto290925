package proyecto290925.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "principal";
    }

    @GetMapping("/crear")
    public String crearTorneo() {
        return "Crear_torneo";
    }
    @GetMapping("/crearBienvenida")
    public String crearTorneoBienvenida() {
        return "Crear_torneo_bienvenida";
    }

    @GetMapping("/registro")
    public String registro() {
        return "Registrarse";
    }

    @GetMapping("/bienvenida")
public String bienvenida() {
    return "bienvenida";
}
}
