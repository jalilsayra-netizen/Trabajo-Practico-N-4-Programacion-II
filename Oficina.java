package Ejercicio4;

public class Oficina {

    private int numero;
    private Inventario inventario;

    public Oficina(int numero) {
        this.numero = numero;
        this.inventario = new Inventario();
    }

    public Inventario getInventario() {
        return inventario;
    }

}
