package Ejercicio7;

public class Main {

    public static void main(String[] args) {

        Facultad facultad =
                new Facultad("Ingenieria");

        Carrera carrera =
                new Carrera(
                        "Ingenieria Informatica",
                        "Plan 2025"
                );

        Materia programacion =
                new Materia(
                        "Programacion II",
                        120
                );

        Docente docente =
                new Docente(
                        "Tulio",
                        20
                );

        programacion.agregarDocente(docente);

        carrera.agregarMateria(programacion);

        facultad.agregarCarrera(carrera);

        System.out.println(
                "Facultad creada correctamente"
        );
    }
}