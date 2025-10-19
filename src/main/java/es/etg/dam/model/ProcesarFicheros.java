package es.etg.dam.model;

import java.util.List;

public class ProcesarFicheros {

    private final ProcesoLs procesoLs = new ProcesoLs();
    private final ProcesoGrep procesoGrep = new ProcesoGrep();

    public List<String> obtenerArchivosConA(String ruta) {
        List<String> listado = procesoLs.ejecutarLS(ruta);
        return procesoGrep.ejecutarGrep(listado, "a");
    }
}
