package Ejercicio1;

public class Usuario {

    private String nombre;
    private Billetera billetera;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.billetera = new Billetera();
    }

    public Billetera getBilletera() {
        return billetera;
    }
}
