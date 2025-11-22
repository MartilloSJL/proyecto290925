package proyecto290925.model;

import java.time.LocalDateTime;

public class Resultado {
    private Long id;
    private Long equipoLocalId;
    private Long equipoVisitanteId;
    private int golesLocal;
    private int golesVisitante;
    private LocalDateTime fecha;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEquipoLocalId() { return equipoLocalId; }
    public void setEquipoLocalId(Long equipoLocalId) { this.equipoLocalId = equipoLocalId; }

    public Long getEquipoVisitanteId() { return equipoVisitanteId; }
    public void setEquipoVisitanteId(Long equipoVisitanteId) { this.equipoVisitanteId = equipoVisitanteId; }

    public int getGolesLocal() { return golesLocal; }
    public void setGolesLocal(int golesLocal) { this.golesLocal = golesLocal; }

    public int getGolesVisitante() { return golesVisitante; }
    public void setGolesVisitante(int golesVisitante) { this.golesVisitante = golesVisitante; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
}