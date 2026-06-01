package Ejercicio4;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<Mueble> muebles;

    public Inventario() {
        this.muebles = new ArrayList<>();
    }

    public void agregarMueble(Mueble mueble) {
        muebles.add(mueble);
    }

}
