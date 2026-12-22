package david.infraestructura;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import david.dominio.Jugador;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JugadorRepositorioJSON implements JugadorRepositorio {
    private final String rutaArchivo;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public JugadorRepositorioJSON(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<Jugador> obtenerTodos() {
        File file = new File(rutaArchivo);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<Jugador>>() {}.getType();
            List<Jugador> lista = gson.fromJson(reader, listType);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error leyendo JSON de jugadores: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public void guardar(Jugador jugador) {
        List<Jugador> jugadores = obtenerTodos();
        jugadores.add(jugador);
        try (Writer writer = new FileWriter(rutaArchivo)) {
            gson.toJson(jugadores, writer);
        } catch (IOException e) {
            System.err.println("Error guardando JSON de jugadores: " + e.getMessage());
        }
    }
}
