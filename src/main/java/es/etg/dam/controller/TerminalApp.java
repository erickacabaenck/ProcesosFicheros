package es.etg.dam.controller;

import java.util.List;

import es.etg.dam.model.ProcesarFicheros;
import es.etg.dam.view.ViewApp;

public class TerminalApp {

    public static void main(String[] args) {
        ProcesarFicheros modelo = new ProcesarFicheros();
        ViewApp vista = new ViewApp();

        String ruta = "."; // ruta actual
        List<String> resultado = modelo.obtenerArchivosConA(ruta);

        vista.mostrarResultado(resultado);
    }
}
