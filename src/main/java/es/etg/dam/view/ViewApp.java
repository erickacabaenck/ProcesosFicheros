package es.etg.dam.view;

import java.util.List;

public class ViewApp {

    public void mostrarResultado(List<String> listado) {
        System.out.println("\n--- RESULTADO ---");
        listado.forEach(System.out::println);
        System.out.println("-----------------\n");
    }
}
