package david.aplicacion;

import david.dominio.Configuracion;
import david.infraestructura.JugadorRepositorio;
import david.infraestructura.JugadorRepositorioDB;
import david.infraestructura.JugadorRepositorioJSON;
import david.infraestructura.JugadorRepositorioTXT;

public class JugadorRepositorioFactory {
    public static JugadorRepositorio crear(Configuracion config) {
        String origen = config.getOrigenDatos() != null ? config.getOrigenDatos().toUpperCase() : "JSON";
        switch (origen) {
            case "TXT":
                return new JugadorRepositorioTXT(config.getRutaJugadoresTxt());
            case "DB":
                return new JugadorRepositorioDB(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
            case "JSON":
            default:
                return new JugadorRepositorioJSON(config.getRutaJugadoresJson());
        }
    }
}
