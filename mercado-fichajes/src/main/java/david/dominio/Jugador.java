package david.dominio;

public class Jugador {
    private int dorsal;
    private String nombre;
    private String posicion;
    private String clubActual;
    private double valorMercado; // En millones de euros

    public Jugador() {
    }

    public Jugador(int dorsal, String nombre, String posicion, String clubActual, double valorMercado) {
        this.dorsal = dorsal;
        this.nombre = nombre;
        this.posicion = posicion;
        this.clubActual = clubActual;
        this.valorMercado = valorMercado;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public String getClubActual() {
        return clubActual;
    }

    public void setClubActual(String clubActual) {
        this.clubActual = clubActual;
    }

    public double getValorMercado() {
        return valorMercado;
    }

    public void setValorMercado(double valorMercado) {
        this.valorMercado = valorMercado;
    }

    @Override
    public String toString() {
        return String.format("#%d %s (%s) - %s | Valor: %.1fM EUR",
                dorsal, nombre, posicion, clubActual, valorMercado);
    }
}
