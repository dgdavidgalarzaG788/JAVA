package david.aplicacion;

import david.infraestructura.JugadorRepositorio;
import david.presentacion.JugadorConsola;
import david.presentacion.JugadorSalida;
import david.presentacion.JugadorTabla;
import david.presentacion.JugadorVentana;

public class JugadorSalidaFactory {
    public static JugadorSalida crear(String tipoSalida, JugadorRepositorio repositorio) {
        String tipo = tipoSalida != null ? tipoSalida.toUpperCase() : "CONSOLA";
        switch (tipo) {
            case "VENTANA":
                return new JugadorVentana(repositorio);
            case "TABLA":
                return new JugadorTabla();
            case "CONSOLA":
            default:
                return new JugadorConsola();
        }
    }
}
