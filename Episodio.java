package Ejercicio6;

import java.util.ArrayList;

public class Episodio {

    private String nombre;
    private int duracion;
    private ArrayList<Actor> actores;

    public Episodio(String nombre, int duracion) {

        this.nombre = nombre;
        this.duracion = duracion;
        this.actores = new ArrayList<>();

    }

    public int getDuracion() {
        return duracion;
    }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

}
