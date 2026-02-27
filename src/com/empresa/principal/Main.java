package com.empresa.principal;

import com.empresa.modelo.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra POLIMORFISMO
 * El método calcularSalario() funciona DIFERENTE para cada tipo de empleado
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        SISTEMA DE NÓMINA - POLIMORFISMO EN ACCIÓN         ║");
        System.out.println("║    El mismo método calcularSalario() funciona diferente   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // ═══════════════════════════════════════════════════════════
        // CREAR DIFERENTES TIPOS DE EMPLEADOS
        // ═══════════════════════════════════════════════════════════

        List<Empleado> empleados = new ArrayList<>();

        // 1. EMPLEADO ASALARIADO
        EmpleadoAsalariado emp1 = new EmpleadoAsalariado("Ana García","E001","Recursos Humanos",3000.00);
        empleados.add(emp1);

        // 2. EMPLEADO POR HORAS (sin horas extra)
        EmpleadoPorHoras emp2 = new EmpleadoPorHoras("Carlos López","E002","Soporte Técnico",25.00,160);
        empleados.add(emp2);

        // 3. EMPLEADO POR HORAS (CON horas extra)
        EmpleadoPorHoras emp3 = new EmpleadoPorHoras("María Rodríguez","E003","Soporte Técnico",25.00,180);
        empleados.add(emp3);


        // 6. FREELANCER
        Freelancer freelancer = new Freelancer("Pedro Ramírez","F001","Desarrollo");
        // Agregar proyectos completados
        freelancer.agregarProyecto("Sitio Web E-commerce", 3500.00);
        freelancer.agregarProyecto("App Móvil", 5000.00);
        freelancer.agregarProyecto("Sistema de Inventario", 4200.00);
        empleados.add(freelancer);

        // ═══════════════════════════════════════════════════════════
        // PARTE 1: MOSTRAR INFORMACIÓN DETALLADA DE CADA EMPLEADO
        // ═══════════════════════════════════════════════════════════

        System.out.println("\n" + "═".repeat(60));
        System.out.println("  PARTE 1: INFORMACIÓN DETALLADA DE CADA EMPLEADO");
        System.out.println("═".repeat(60));

        for (Empleado empleado : empleados) {
            empleado.mostrarInfo();
        }

        // ═══════════════════════════════════════════════════════════
        // PARTE 2: DEMOSTRACIÓN DE POLIMORFISMO
        // ═══════════════════════════════════════════════════════════

        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("  PARTE 2: POLIMORFISMO EN ACCIÓN");
        System.out.println("  El MISMO método calcularSalario() funciona DIFERENTE");
        System.out.println("═".repeat(60) + "\n");

        System.out.println("POLIMORFISMO: Usando la misma referencia (Empleado) para todos\n");

        for (Empleado empleado : empleados) {
            //POLIMORFISMO: La misma llamada funciona diferente para cada tipo
            double salario = empleado.calcularSalario();

            System.out.println("• " + empleado.getNombre() + " (" + empleado.getTipoEmpleado() + ")");
            System.out.println("  → Salario calculado: $" + String.format("%.2f", salario));
            System.out.println();
        }


    }


}
