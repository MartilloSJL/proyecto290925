package proyecto290925.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import proyecto290925.model.Resultado;

@Service
public class ResultadoServiceImpl implements ResultadoService {
    @Override
    public List<Resultado> ultimos(int top) {
        List<Resultado> list = new ArrayList<>();
        for (int i = 0; i < top; i++) {
            Resultado r = new Resultado();
            r.setId((long) (i + 1));
            r.setEquipoLocalId(1L);
            r.setEquipoVisitanteId(2L);
            r.setGolesLocal(2 + i % 3);
            r.setGolesVisitante(i % 2);
            r.setFecha(LocalDateTime.now().minusDays(i));
            list.add(r);
        }
        return list;
    }
}