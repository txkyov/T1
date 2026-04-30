/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

/**
 *
 * @author UCC20318
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TrabajadorController controller = new TrabajadorController();
            int opcion = 0;
            
            while (opcion != 3) {
                System.out.println("=== SISTEMA INNOVADORES S.A. ===");
                System.out.println("1. Agregar Trabajador");
                System.out.println("2. Listar Trabajadores");
                System.out.println("3. Salir");
                System.out.print("Seleccione una opción: ");
                
                try {
                    opcion = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (opcion == 1) {
                        System.out.print("Nombre: ");
                        String nombre = scanner.nextLine();
                        
                        System.out.print("Tipo Documento (DNI/Residencia): ");
                        String tipoDoc = scanner.nextLine();
                        
                        System.out.print("Número de Documento: ");
                        String numDoc = scanner.nextLine();
                        
                        System.out.print("Régimen (728/Locacion): ");
                        String regimen = scanner.nextLine();
                        
                        System.out.print("Tipo Pensión (Integra/Prima/Habitat/ONP o 'Ninguna'): ");
                        String pension = scanner.nextLine();
                        
                        System.out.print("¿Tiene hijos? (true/false): ");
                        boolean hijos = scanner.nextBoolean();
                        
                        System.out.print("¿Turno nocturno? (true/false): ");
                        boolean noche = scanner.nextBoolean();
                        
                        System.out.print("Sueldo Base: ");
                        double sueldo = scanner.nextDouble();
                        
                        
                        Trabajador nuevoTrabajador = new Trabajador(nombre, tipoDoc, numDoc, regimen, pension, hijos, noche, sueldo);
                        controller.agregarTrabajador(nuevoTrabajador);
                        
                    } else if (opcion == 2) {
                        controller.listarTrabajadores();
                    }
                    
                } catch (InputMismatchException e) {
                    System.out.println("Error: Tipo de dato ingresado incorrecto. Intente nuevamente.");
                } catch (Exception e) {
                    
                    System.out.println(e.getMessage());
                }
            }
        }
        System.out.println("Sistema finalizado.");
    }
}
