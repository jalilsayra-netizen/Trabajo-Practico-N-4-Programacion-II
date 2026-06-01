package Ejercicio1;

public class main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario("Nahir");

        Cuenta pesos = new Cuenta("Pesos", 10000);
        Cuenta dolares = new Cuenta("Dolares", 500);

        usuario.getBilletera().agregarCuenta(pesos);
        usuario.getBilletera().agregarCuenta(dolares);

        System.out.println(usuario.getBilletera().saldoTotal());
    }
}
