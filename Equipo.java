package Ejercicio5;

import java.util.ArrayList;

public class Equipo {

    private String nombre;
    private ArrayList<Jugador> jugadores;
    private ArrayList<Trofeo> trofeos;

    public Equipo(String nombre) {

        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
        this.trofeos = new ArrayList<>();

    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
    }

    public void agregarTrofeo(Trofeo trofeo) {
        trofeos.add(trofeo);
    }

}
