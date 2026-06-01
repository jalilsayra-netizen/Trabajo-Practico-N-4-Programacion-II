package Ejercicio2;

public class Paciente {

    private String nombre;
    private ExpedienteClinico expediente;

    public Paciente(String nombre) {
        this.nombre = nombre;
        this.expediente = new ExpedienteClinico();
    }

    public ExpedienteClinico getExpediente() {
        return expediente;
    }
}
