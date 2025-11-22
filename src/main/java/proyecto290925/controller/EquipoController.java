package proyecto290925.controller;

import org.springframework.web.bind.annotation.*;
import proyecto290925.model.Equipo;
import proyecto290925.service.EquipoService;
import java.util.List;

@RestController
@RequestMapping("/api/equipos")
@CrossOrigin("*") // permite conexión desde tu frontend
public class EquipoController {
    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Equipo obtener(@PathVariable Long id) {
        return service.obtener(id).orElse(null);
    }

    @PostMapping
    public Equipo crear(@RequestBody Equipo e) {
        return service.crear(e);
    }

    @PutMapping("/{id}")
    public Equipo actualizar(@PathVariable Long id, @RequestBody Equipo e) {
        return service.actualizar(id, e);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
