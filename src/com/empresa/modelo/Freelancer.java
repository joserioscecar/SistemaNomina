package com.empresa.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * FREELANCER (Trabajador Independiente)
 * Salario = Suma de todos los proyectos completados
 */
public class Freelancer extends Empleado {
    
    private List<Proyecto> proyectosCompletados;
    
    public Freelancer(String nombre, String id, String departamento) {
        super(nombre, id, departamento);
        this.proyectosCompletados = new ArrayList<>();
    }
    
    /**
     * Agregar un proyecto completado
     */
    public void agregarProyecto(String nombreProyecto, double pago) {
        proyectosCompletados.add(new Proyecto(nombreProyecto, pago));
    }
    
    /**
     * IMPLEMENTACIÓN ESPECÍFICA - POLIMORFISMO
     * Para freelancers: suma de todos los proyectos + bono antigüedad
     */
    @Override
    public double calcularSalario() {
        double totalProyectos = 0;
        for (Proyecto proyecto : proyectosCompletados) {
            totalProyectos += proyecto.getPago();
        }
        

        return totalProyectos;
    }
    
    @Override
    public String getTipoEmpleado() {
        return "FREELANCER";
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        
        System.out.println("\nDETALLE DE CÁLCULO:");
        System.out.println("  Proyectos completados: " + proyectosCompletados.size());
        
        double totalProyectos = 0;
        for (Proyecto proyecto : proyectosCompletados) {
            System.out.println("    • " + proyecto.getNombre() + ": $" + 
                             String.format("%.2f", proyecto.getPago()));
            totalProyectos += proyecto.getPago();
        }
        
        System.out.println("  Subtotal proyectos: $" + String.format("%.2f", totalProyectos));
        System.out.println("  ----------------------------------");
        System.out.println("  TOTAL: $" + String.format("%.2f", calcularSalario()));
    }
    
    public List<Proyecto> getProyectosCompletados() {
        return proyectosCompletados;
    }
    
    /**
     * Clase interna para representar un proyecto
     */
    private class Proyecto {
        private String nombre;
        private double pago;
        
        public Proyecto(String nombre, double pago) {
            this.nombre = nombre;
            this.pago = pago;
        }
        
        public String getNombre() {
            return nombre;
        }
        
        public double getPago() {
            return pago;
        }
    }
}
