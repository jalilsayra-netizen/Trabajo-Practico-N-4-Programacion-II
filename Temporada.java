package Ejercicio6;

import java.util.ArrayList;

public class Temporada {

    private ArrayList<Episodio> episodios;

    public Temporada() {
        episodios = new ArrayList<>();
    }

    public void agregarEpisodio(Episodio episodio) {
        episodios.add(episodio);
    }

    public int duracionTotal() {

        int total = 0;

        for (Episodio e : episodios) {
            total += e.getDuracion();
        }

        return total;
    }

}
