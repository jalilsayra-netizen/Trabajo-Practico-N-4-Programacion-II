package Ejercicio7;

import java.util.ArrayList;

public class Materia {

    private String nombre;
    private int cargaHoraria;
    private ArrayList<Docente> docentes;

    public Materia(String nombre, int cargaHoraria) {

        this.nombre = nombre;
        this.cargaHoraria = cargaHoraria;
        this.docentes = new ArrayList<>();

    }

    public void agregarDocente(Docente docente) {
        docentes.add(docente);
    }
}
