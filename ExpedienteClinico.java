package Ejercicio2;

import java.util.ArrayList;

public class ExpedienteClinico {

    private ArrayList<EntradaMedica> entradas;

    public ExpedienteClinico() {
        entradas = new ArrayList<>();
    }

    public void agregarEntrada(EntradaMedica entrada) {
        entradas.add(entrada);
    }
}