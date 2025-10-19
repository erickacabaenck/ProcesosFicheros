package es.etg.dam.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ProcesoLs {

    public List<String> ejecutarLS(String ruta) {
        List<String> salida = new ArrayList<>();

        try {
            ProcessBuilder pb = new ProcessBuilder("bash", "-c", "ls " + ruta);
            Process proceso = pb.start();

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    salida.add(linea);
                }
            }

            proceso.waitFor();

        } catch (IOException | InterruptedException e) {
            salida.add("Error al ejecutar ls: " + e.getMessage());
        }

        return salida;
    }
}
