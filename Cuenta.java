package Ejercicio1;

public class Cuenta {

    private String tipo;
    private double saldo;

    public Cuenta(String tipo, double saldo) {
        this.tipo = tipo;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }
}