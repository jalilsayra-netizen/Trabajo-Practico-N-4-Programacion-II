package Ejercicio7;

import java.util.ArrayList;

public class Carrera {

    private String nombre;
    private String planEstudios;
    private ArrayList<Materia> materias;

    public Carrera(String nombre, String planEstudios) {

        this.nombre = nombre;
        this.planEstudios = planEstudios;
        this.materias = new ArrayList<>();

    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }
}
