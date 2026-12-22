package david.dominio;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.Reader;

public class Configuracion {
    private String origenDatos;
    private String salida;
    private String rutaJugadoresTxt;
    private String rutaJugadoresJson;
    private String rutaClubesTxt;
    private String rutaClubesJson;
    private String dbUrl;
    private String dbUsuario;
    private String dbClave;

    public static Configuracion cargar(String rutaArchivo) {
        try (Reader reader = new FileReader(rutaArchivo)) {
            return new Gson().fromJson(reader, Configuracion.class);
        } catch (Exception e) {
            System.err.println("Error al cargar configuracion desde " + rutaArchivo + ": " + e.getMessage());
            Configuracion defecto = new Configuracion();
            defecto.origenDatos = "JSON";
            defecto.salida = "CONSOLA";
            defecto.rutaJugadoresTxt = "datos/datosJugadores.txt";
            defecto.rutaJugadoresJson = "datos/datosJugadores.json";
            defecto.rutaClubesTxt = "datos/datosClubes.txt";
            defecto.rutaClubesJson = "datos/datosClubes.json";
            return defecto;
        }
    }

    public String getOrigenDatos() { return origenDatos; }
    public String getSalida() { return salida; }
    public String getRutaJugadoresTxt() { return rutaJugadoresTxt; }
    public String getRutaJugadoresJson() { return rutaJugadoresJson; }
    public String getRutaClubesTxt() { return rutaClubesTxt; }
    public String getRutaClubesJson() { return rutaClubesJson; }
    public String getDbUrl() { return dbUrl; }
    public String getDbUsuario() { return dbUsuario; }
    public String getDbClave() { return dbClave; }
}
