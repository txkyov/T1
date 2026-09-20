package javaapplication5;

public class Trabajador {
    private final String nombre;
    private String tipoDocumento;
    private String numeroDocumento;
    private final String regimen; 
    private final String tipoPension; 
    private final boolean tieneHijos;
    private final boolean turnoNoche;
    private final double sueldoBase;

    public Trabajador(String nombre, String tipoDocumento, String numeroDocumento, String regimen, String tipoPension, boolean tieneHijos, boolean turnoNoche, double sueldoBase) throws Exception {
        this.nombre = nombre;
        setNumeroDocumento(tipoDocumento, numeroDocumento); 
        this.regimen = regimen;
        this.tipoPension = tipoPension;
        this.tieneHijos = tieneHijos;
        this.turnoNoche = turnoNoche;
        this.sueldoBase = sueldoBase;
    }


    private void setNumeroDocumento(String tipo, String numero) throws Exception {
        if (tipo.equalsIgnoreCase("DNI") && numero.length() != 8) {
            throw new Exception("Error: El DNI debe tener exactamente 8 dígitos.");
        } else if (tipo.equalsIgnoreCase("Residencia") && numero.length() != 11) {
            throw new Exception("Error: La Residencia Temporal debe tener exactamente 11 dígitos.");
        }
        this.tipoDocumento = tipo;
        this.numeroDocumento = numero;
    }

    public double calcularDescuentoPension() {
        if (regimen.equalsIgnoreCase("Locacion")) return 0.0; 
        return switch (tipoPension.toLowerCase()) {
            case "integra" -> sueldoBase * 0.121;
            case "prima" -> sueldoBase * 0.125;
            case "habitat" -> sueldoBase * 0.127;
            case "onp" -> sueldoBase * 0.13;
            default -> 0.0;
        };
    }

    public double calcularBonificaciones() {
      
        if (regimen.equalsIgnoreCase("Locacion")) return 0.0; 

        double bono = 0;
        if (tieneHijos) bono += 100.0; 
        if (turnoNoche) bono += 150.0; 
        return bono;
    }

    public double calcularSueldoNeto() {
        return sueldoBase - calcularDescuentoPension() + calcularBonificaciones();
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s | %s: %s | Régimen: %s | Pensión: %s | Sueldo Neto: $%.2f",
                nombre, tipoDocumento, numeroDocumento, regimen, tipoPension, calcularSueldoNeto());
    }
}