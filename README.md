# ⭐ Sistema de Nómina - Polimorfismo en Java

## 🎯 ¿Qué es el Polimorfismo?

**Polimorfismo** significa "muchas formas". En programación, permite que el **mismo método** se comporte de **diferentes maneras** según el tipo de objeto que lo llame.

## 📊 Ejemplo del Mundo Real

Imagina que le dices a diferentes personas: **"Trabaja"**

- 👨‍💼 **Gerente**: Dirige reuniones, toma decisiones
- 👨‍💻 **Programador**: Escribe código
- 🎨 **Diseñador**: Crea diseños visuales
- 📞 **Vendedor**: Hace llamadas a clientes

**Mismo comando ("Trabaja"), diferentes acciones según la persona.**

## 🔑 En este Proyecto

### El Problema
Diferentes empleados calculan su salario de forma diferente:

```java
// ❌ SIN polimorfismo - necesitarías hacer esto:
if (empleado es Asalariado) {
    salario = salarioFijo + bonoAntiguedad;
} else if (empleado es PorHoras) {
    salario = horas * tarifa + horasExtra + bonoAntiguedad;
} else if (empleado es PorComision) {
    salario = base + comision + bonoAntiguedad;
} // ... y así para cada tipo
```

### La Solución con Polimorfismo

```java
// ✅ CON polimorfismo - una sola línea para todos:
double salario = empleado.calcularSalario();
```

## 📋 Tipos de Empleados y sus Cálculos

### 1️⃣ Empleado Asalariado
```
Salario = Salario fijo mensual + Bono antigüedad
```
**Ejemplo:** Ana tiene salario fijo de $3,000 + 5 años antigüedad
- Salario base: $3,000
- Bono antigüedad (5 años × 2%): $300
- **Total: $3,300**

### 2️⃣ Empleado Por Horas
```
Salario = (Horas normales × Tarifa) + (Horas extra × Tarifa × 1.5) + Bono antigüedad
```
**Ejemplo:** María trabajó 180 horas a $25/hora + 2 años antigüedad
- Horas normales (160): $4,000
- Horas extra (20 × $25 × 1.5): $750
- Subtotal: $4,750
- Bono antigüedad (2 años × 2%): $190
- **Total: $4,940**

### 3️⃣ Empleado Por Comisión
```
Salario = Salario base + (Ventas × % Comisión) + Bono antigüedad
```
**Ejemplo:** Juan vendió $50,000 con 10% comisión + 4 años antigüedad
- Salario base: $1,500
- Comisión (10% de $50,000): $5,000
- Subtotal: $6,500
- Bono antigüedad (4 años × 2%): $520
- **Total: $7,020**

### 4️⃣ Gerente
```
Salario = Salario base + Bono desempeño + (Empleados a cargo × $200) + Bono antigüedad
```
**Ejemplo:** Laura tiene 15 empleados a cargo + 8 años antigüedad
- Salario base: $5,000
- Bono desempeño: $2,000
- Bono equipo (15 × $200): $3,000
- Subtotal: $10,000
- Bono antigüedad (8 años × 2%): $1,600
- **Total: $11,600**

### 5️⃣ Freelancer
```
Salario = Suma de todos los proyectos + Bono antigüedad
```
**Ejemplo:** Pedro completó 3 proyectos + 1 año antigüedad
- Proyecto 1: $3,500
- Proyecto 2: $5,000
- Proyecto 3: $4,200
- Subtotal: $12,700
- Bono antigüedad (1 año × 2%): $254
- **Total: $12,954**

## 🎨 Diagrama UML

```
           ┌─────────────────────────┐
           │    <<abstract>>         │
           │      Empleado           │
           ├─────────────────────────┤
           │ # nombre: String        │
           │ # id: String            │
           │ # antiguedad: int       │
           ├─────────────────────────┤
           │ + calcularSalario()     │ ← Método abstracto
           │   <<abstract>>          │
           └─────────────────────────┘
                      △
                      │ Herencia
          ┌───────────┼───────────┬──────────┬───────────┐
          │           │           │          │           │
    ┌─────▽─────┐┌───▽───┐┌─────▽────┐┌────▽────┐┌────▽────┐
    │Asalariado ││PorHoras││PorComision││ Gerente ││Freelancer│
    ├───────────┤├────────┤├───────────┤├─────────┤├──────────┤
    │+ calcular ││+ calcular││+ calcular││+ calcular││+ calcular│
    │  Salario()││  Salario()││  Salario()││  Salario()││  Salario()│
    └───────────┘└────────┘└───────────┘└─────────┘└──────────┘
         ↓            ↓           ↓            ↓           ↓
    Salario      Horas ×     Base +      Base +      Suma de
    fijo +       tarifa +    comisión +  bonos +     proyectos +
    bono         extras +    bono        bono        bono
```

## ⭐ Ventajas del Polimorfismo

### 1. Código Simplificado
```java
// Sin importar el tipo, la misma llamada funciona:
for (Empleado emp : empleados) {
    double salario = emp.calcularSalario(); // ✅ Una sola línea
}
```

### 2. Fácil de Extender
```java
// Agregar nuevo tipo = crear nueva clase
public class EmpleadoPasante extends Empleado {
    @Override
    public double calcularSalario() {
        return 1000; // Salario fijo de pasantes
    }
}
// ¡No hay que modificar el código existente!
```

### 3. Mantenible
- Cada clase maneja su propia lógica
- Cambios en un tipo no afectan otros
- Fácil de probar y depurar

### 4. Flexible
- Agregar nuevas formas de calcular salario
- Sin romper código existente
- Sistema escalable

## 📁 Estructura del Proyecto

```
PolimorfismoSalarios/
├── src/
│   └── com/
│       └── empresa/
│           ├── modelo/
│           │   ├── Empleado.java                (Clase abstracta)
│           │   ├── EmpleadoAsalariado.java      (Salario fijo)
│           │   ├── EmpleadoPorHoras.java        (Por horas + extras)
│           │   ├── EmpleadoPorComision.java     (Base + comisión)
│           │   ├── Gerente.java                 (Con bonos múltiples)
│           │   └── Freelancer.java              (Por proyectos)
│           └── principal/
│               └── Main.java                    (Demostración)
└── README.md
```

## 🚀 Cómo Ejecutar

1. Abre NetBeans
2. Importa el proyecto
3. Ejecuta `Main.java`
4. Observa cómo el mismo método produce diferentes resultados

## 📊 Salida del Programa

El programa muestra:
1. Información detallada de cada empleado
2. Cálculo de salario con desglose
3. Polimorfismo en acción
4. Nómina total
5. Comparación por tipos
6. Simulación de aumento de antigüedad

## 💡 Concepto Clave

```java
// ⭐ POLIMORFISMO:
Empleado emp = new EmpleadoAsalariado(...);  // Referencia de tipo padre
double salario = emp.calcularSalario();       // Llama al método de la clase hija
```

**El método que se ejecuta depende del OBJETO REAL, no del tipo de referencia.**

## 🎓 Conclusión

El polimorfismo permite:
- ✅ Escribir código más limpio y mantenible
- ✅ Tratar diferentes objetos de manera uniforme
- ✅ Extender funcionalidad sin modificar código existente
- ✅ Implementar diferentes comportamientos con la misma interfaz

**"Una interfaz, múltiples implementaciones"**
