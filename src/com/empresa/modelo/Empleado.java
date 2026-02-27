package com.empresa.modelo;

/**
 * Clase abstracta base - EMPLEADO
 * Define la estructura común para todos los empleados
 * El método calcularSalario() es ABSTRACTO - cada tipo lo implementa diferente
 */
public abstract class Empleado {
    
    // Atributos comunes
    protected String nombre;
    protected final String id;
    protected String departamento;

    public Empleado(String nombre, String id, String departamento) {
        this.nombre = nombre;
        this.id = id;
        this.departamento = departamento;

    }
    
    /**
     *  MÉTODO ABSTRACTO - POLIMORFISMO
     * Cada tipo de empleado calculará su salario de forma diferente
     */
    public abstract double calcularSalario();
    
    /**
     * Método para obtener el tipo de empleado
     */
    public abstract String getTipoEmpleado();

    /**
     * Mostrar información del empleado
     */
    public void mostrarInfo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("TIPO: " + getTipoEmpleado());
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Departamento: " + departamento);
        System.out.println("SALARIO TOTAL: $" + String.format("%.2f", calcularSalario()));
        System.out.println("=".repeat(50));
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public String getId() {
        return id;
    }
    
    public String getDepartamento() {
        return departamento;
    }


}
