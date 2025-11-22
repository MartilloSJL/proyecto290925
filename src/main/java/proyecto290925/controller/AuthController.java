package proyecto290925.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import proyecto290925.service.AuthService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){ this.authService = authService; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body){
        String correo = body.getOrDefault("correo",""); // tu input name
        String password = body.getOrDefault("password",""); // tu input name
        boolean ok = authService.login(correo, password);
        if(ok) return ResponseEntity.ok(Map.of("success", true, "message", "Login correcto"));
        return ResponseEntity.status(401).body(Map.of("success", false, "message", "Credenciales inválidas"));
    }
}