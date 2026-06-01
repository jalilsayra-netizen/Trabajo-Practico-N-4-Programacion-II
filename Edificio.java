package Ejercicio4;

import java.util.ArrayList;

public class Edificio {

    private String nombre;
    private ArrayList<Oficina> oficinas;

    public Edificio(String nombre) {
        this.nombre = nombre;
        this.oficinas = new ArrayList<>();
    }

    public void agregarOficina(Oficina oficina) {
        oficinas.add(oficina);
    }

}
