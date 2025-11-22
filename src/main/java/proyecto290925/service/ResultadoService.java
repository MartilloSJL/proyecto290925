package proyecto290925.service;


import java.util.List;

import proyecto290925.model.Resultado;

public interface ResultadoService {
    List<Resultado> ultimos(int top);
}