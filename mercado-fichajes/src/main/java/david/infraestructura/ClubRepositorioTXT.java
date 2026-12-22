package david.infraestructura;

import david.dominio.Club;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClubRepositorioTXT {
    private final String rutaArchivo;

    public ClubRepositorioTXT(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public List<Club> obtenerTodos() {
        List<Club> clubes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    clubes.add(new Club(
                            Integer.parseInt(partes[0].trim()),
                            partes[1].trim(),
                            partes[2].trim(),
                            partes[3].trim(),
                            Double.parseDouble(partes[4].trim())
                    ));
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo TXT de clubes: " + e.getMessage());
        }
        return clubes;
    }
}
