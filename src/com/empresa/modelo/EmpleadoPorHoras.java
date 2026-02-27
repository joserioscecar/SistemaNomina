package com.empresa.modelo;

/**
 * EMPLEADO POR HORAS
 * Salario = (Horas trabajadas × Tarifa por hora) + Horas extra
 */
public class EmpleadoPorHoras extends Empleado {
    
    private double tarifaPorHora;
    private int horasTrabajadas;
    private static final int HORAS_NORMALES = 160; // 40 horas/semana × 4 semanas
    private static final double FACTOR_HORA_EXTRA = 1.5; // 50% más por hora extra
    
    public EmpleadoPorHoras(String nombre, String id, String departamento,  double tarifaPorHora, int horasTrabajadas) {
        super(nombre, id, departamento);
        this.tarifaPorHora = tarifaPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }
    
    /**
     * IMPLEMENTACIÓN ESPECÍFICA - POLIMORFISMO
     * Para empleados por horas: horas × tarifa + horas extra
     */
    @Override
    public double calcularSalario() {
        if (horasTrabajadas <= HORAS_NORMALES) {
            return horasTrabajadas * tarifaPorHora;
        }

        double salarioNormal = HORAS_NORMALES * tarifaPorHora;
        double salarioExtra = (horasTrabajadas - HORAS_NORMALES) * tarifaPorHora * FACTOR_HORA_EXTRA;

        return salarioNormal + salarioExtra;
    }
    
    @Override
    public String getTipoEmpleado() {
        return "EMPLEADO POR HORAS";
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        
        int horasNormales = Math.min(horasTrabajadas, HORAS_NORMALES);
        int horasExtra = Math.max(0, horasTrabajadas - HORAS_NORMALES);
        
        System.out.println("\nDETALLE DE CÁLCULO:");
        System.out.println("  Tarifa por hora: $" + String.format("%.2f", tarifaPorHora));
        System.out.println("  Horas normales trabajadas: " + horasNormales + " hrs");
        System.out.println("    → " + horasNormales + " hrs × $" + tarifaPorHora + 
                         " = $" + String.format("%.2f", horasNormales * tarifaPorHora));
        
        if (horasExtra > 0) {
            System.out.println("  Horas extra: " + horasExtra + " hrs (pago 1.5x)");
            System.out.println("    → " + horasExtra + " hrs × $" + tarifaPorHora + 
                             " × 1.5 = $" + String.format("%.2f", horasExtra * tarifaPorHora * FACTOR_HORA_EXTRA));
        }
        
        double salarioBase = (horasNormales * tarifaPorHora) + 
                           (horasExtra * tarifaPorHora * FACTOR_HORA_EXTRA);
        System.out.println("  ----------------------------------");
        System.out.println("  TOTAL: $" + String.format("%.2f", calcularSalario()));
    }
    
    public double getTarifaPorHora() {
        return tarifaPorHora;
    }
    
    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaPorHora = tarifaPorHora;
    }
    
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
}
