package Ejercicio6;

import java.util.ArrayList;

public class Serie {

    private String nombre;
    private ArrayList<Temporada> temporadas;

    public Serie(String nombre) {

        this.nombre = nombre;
        this.temporadas = new ArrayList<>();

    }

    public void agregarTemporada(Temporada temporada) {
        temporadas.add(temporada);
    }

    public int duracionTotal() {

        int total = 0;

        for (Temporada t : temporadas) {
            total += t.duracionTotal();
        }

        return total;
    }

}
