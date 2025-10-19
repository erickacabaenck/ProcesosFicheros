package es.etg.dam.model;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ProcesoGrep {

    public List<String> ejecutarGrep(List<String> entrada, String filtro) {
        if (entrada == null || filtro == null) return Collections.emptyList();
        return entrada.stream()
                      .filter(linea -> linea.contains(filtro))
                      .collect(Collectors.toList());
    }
}
