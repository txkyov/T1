package javaapplication5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class JavaApplication5 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TrabajadorController controller = new TrabajadorController();
            int opcion = 0;
            
            while (opcion != 3) {
                System.out.println("\n=== SISTEMA INNOVADORES S.A. ===");
                System.out.println("1. Agregar Trabajador");
                System.out.println("2. Listar Trabajadores");
                System.out.println("3. Salir");
                System.out.print("Seleccione una opcion: ");
                
                try {
                    opcion = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (opcion == 1) {
                        System.out.print("Nombre: ");
                        String nombre = scanner.nextLine();
                        
                        System.out.print("Tipo Documento (DNI/Residencia): ");
                        String tipoDoc = scanner.nextLine();
                        
                        System.out.print("Numero de Documento: ");
                        String numDoc = scanner.nextLine();
                        
                        System.out.print("Regimen (728/Locacion): ");
                        String regimen = scanner.nextLine();
                        
                        System.out.print("Tipo Pension (Integra/Prima/Habitat/ONP o 'Ninguna'): ");
                        String pension = scanner.nextLine();
                        
                        
                        System.out.print("Tiene hijos? (si/no): ");
                        String respuestaHijos = scanner.nextLine();
                        boolean hijos = respuestaHijos.equalsIgnoreCase("si") || respuestaHijos.equalsIgnoreCase("s");
                        
                        System.out.print("Turno nocturno? (si/no): ");
                        String respuestaNoche = scanner.nextLine();
                        boolean noche = respuestaNoche.equalsIgnoreCase("si") || respuestaNoche.equalsIgnoreCase("s");
                        
                        System.out.print("Sueldo Base: ");
                        double sueldo = scanner.nextDouble();
                        
                        
                        Trabajador nuevoTrabajador = new Trabajador(nombre, tipoDoc, numDoc, regimen, pension, hijos, noche, sueldo);
                        controller.agregarTrabajador(nuevoTrabajador);
                        
                    } else if (opcion == 2) {
                        controller.listarTrabajadores();
                    }
                    
                } catch (InputMismatchException e) {
                    System.out.println("Error: Tipo de dato ingresado incorrecto. Asegurate de escribir numeros en la opcion y el sueldo.");
                    scanner.nextLine();
                } catch (Exception e) {
                    
                    System.out.println(e.getMessage());
                }
            }
        }
        System.out.println("Sistema finalizado.");
    }
}