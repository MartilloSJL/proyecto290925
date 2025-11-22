package proyecto290925.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import proyecto290925.model.Resultado;
import proyecto290925.service.ResultadoService;

@RestController
@RequestMapping("/api/resultados")
@CrossOrigin
public class ResultadoController {

    private final ResultadoService service;

    public ResultadoController(ResultadoService service) { this.service = service; }

    @GetMapping("/ultimos")
    public List<Resultado> ultimos(@RequestParam(defaultValue = "5") int top){
        return service.ultimos(top);
    }
}