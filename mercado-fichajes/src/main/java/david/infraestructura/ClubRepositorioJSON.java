package david.infraestructura;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import david.dominio.Club;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ClubRepositorioJSON {
    private final String rutaArchivo;
    private final Gson gson = new Gson();

    public ClubRepositorioJSON(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public List<Club> obtenerTodos() {
        File file = new File(rutaArchivo);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<Club>>() {}.getType();
            List<Club> lista = gson.fromJson(reader, listType);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error leyendo JSON de clubes: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
