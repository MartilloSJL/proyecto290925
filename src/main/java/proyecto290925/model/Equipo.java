package proyecto290925.model;

public class Equipo {

    private long id;
    private String nombre;
    private String ciudad;
    private String logo;

    public Equipo() {
    }

    public Equipo(long id, String nombre, String ciudad, String logo) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.logo = logo;
    }

    // Getters y Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
}
