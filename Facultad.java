package Ejercicio7;

import java.util.ArrayList;

public class Facultad {

    private String nombre;
    private ArrayList<Carrera> carreras;

    public Facultad(String nombre) {

        this.nombre = nombre;
        this.carreras = new ArrayList<>();

    }

    public void agregarCarrera(Carrera carrera) {
        carreras.add(carrera);
    }
}
