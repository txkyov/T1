package javaapplication5;

import java.util.ArrayList;
import java.util.List;

public class TrabajadorController {
    private final List<Trabajador> listaTrabajadores;

    public TrabajadorController() {
        this.listaTrabajadores = new ArrayList<>();
    }

    public void agregarTrabajador(Trabajador t) {
        listaTrabajadores.add(t);
        System.out.println("Trabajador agregado con éxito.");
    }

    public void listarTrabajadores() {
        if (listaTrabajadores.isEmpty()) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }
        System.out.println("\n--- Lista de Trabajadores ---");
        for (Trabajador t : listaTrabajadores) {
            System.out.println(t.toString());
        }
        System.out.println("-----------------------------\n");
    }
}