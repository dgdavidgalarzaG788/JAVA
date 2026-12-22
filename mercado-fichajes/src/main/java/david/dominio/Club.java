package david.dominio;

public class Club {
    private int id;
    private String nombre;
    private String pais;
    private String liga;
    private double presupuestoFichajes; // En millones de euros

    public Club() {
    }

    public Club(int id, String nombre, String pais, String liga, double presupuestoFichajes) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.liga = liga;
        this.presupuestoFichajes = presupuestoFichajes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getLiga() {
        return liga;
    }

    public void setLiga(String liga) {
        this.liga = liga;
    }

    public double getPresupuestoFichajes() {
        return presupuestoFichajes;
    }

    public void setPresupuestoFichajes(double presupuestoFichajes) {
        this.presupuestoFichajes = presupuestoFichajes;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s - %s) | Presupuesto: %.1fM EUR",
                id, nombre, pais, liga, presupuestoFichajes);
    }
}
