package proyecto290925.controller;

import org.springframework.web.bind.annotation.*;
import proyecto290925.model.Torneo;
import proyecto290925.service.TorneoService;
import java.util.List;

@RestController
@RequestMapping("/api/torneos")
@CrossOrigin("*")
public class TorneoController {
    private final TorneoService service;

    public TorneoController(TorneoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Torneo> listar() { return service.listar(); }

    @PostMapping
    public Torneo crear(@RequestBody Torneo t) { return service.crear(t); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable long id) {
        service.eliminar(id);
}
}
