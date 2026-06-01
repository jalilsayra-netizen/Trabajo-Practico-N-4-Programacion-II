package Ejercicio3;

import java.util.ArrayList;

public class TrenAzucarero {

    private Locomotora locomotora;
    private HojaRuta hojaRuta;
    private ArrayList<VagonCañero> vagones;

    public TrenAzucarero(Locomotora locomotora, HojaRuta hojaRuta) {

        this.locomotora = locomotora;
        this.hojaRuta = hojaRuta;
        this.vagones = new ArrayList<>();

    }

    public void agregarVagon(VagonCañero vagon) {
        vagones.add(vagon);
    }

    public double capacidadTotal() {

        double total = 0;

        for (VagonCañero v : vagones) {
            total += v.getCapacidad();
        }

        return total;
    }

}