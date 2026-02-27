package com.empresa.modelo;

/**
 * EMPLEADO ASALARIADO
 * Salario = Salario base mensual fijo
 */
public class EmpleadoAsalariado extends Empleado {
    
    private double salarioMensualFijo;
    
    public EmpleadoAsalariado(String nombre, String id, String departamento,double salarioMensualFijo) {
        super(nombre, id, departamento);
        this.salarioMensualFijo = salarioMensualFijo;
    }
    
    /**
     * IMPLEMENTACIÓN ESPECÍFICA - POLIMORFISMO
     * Para empleados asalariados: salario fijo
     */
    @Override
    public double calcularSalario() {

        return salarioMensualFijo;
    }
    
    @Override
    public String getTipoEmpleado() {
        return "EMPLEADO ASALARIADO";
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("\nDETALLE DE CÁLCULO:");
        System.out.println("  Salario mensual fijo: $" + String.format("%.2f", salarioMensualFijo));
        System.out.println("  ----------------------------------");
        System.out.println("  TOTAL: $" + String.format("%.2f", calcularSalario()));
    }
    
    public double getSalarioMensualFijo() {
        return salarioMensualFijo;
    }
    
    public void setSalarioMensualFijo(double salarioMensualFijo) {
        this.salarioMensualFijo = salarioMensualFijo;
    }
}
