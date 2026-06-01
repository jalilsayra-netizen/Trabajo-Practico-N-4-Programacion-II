package Ejercicio1;

import java.util.ArrayList;

public class Billetera {

    private ArrayList<Cuenta> cuentas;
    private ArrayList<tarjetadecredito> tarjetas;

    public Billetera() {
        cuentas = new ArrayList<>();
        tarjetas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public void agregarTarjeta(tarjetadecredito tarjeta) {
        tarjetas.add(tarjeta);
    }

    public double saldoTotal() {

        double total = 0;

        for (Cuenta c : cuentas) {
            total += c.getSaldo();
        }

        return total;
    }
}
