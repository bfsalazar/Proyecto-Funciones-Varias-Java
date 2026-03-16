/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication21;

/**
 *
 * @author Usuario
 */

/**
 * @author Usuario
 */
public class JavaApplication21 {

    public static double calcularPromedioNotas(double nota1, double nota2, double nota3) {
        if (nota1 < 0 || nota1 > 10 || nota2 < 0 || nota2 > 10 || nota3 < 0 || nota3 > 10) {
            System.out.println("Error: Las notas deben estar entre 0 y 10");
            return -1;
        }
        return (nota1 + nota2 + nota3) / 3;
    }

    public static double calcularTotalCompra(double precioUnitario, int cantidadArticulos) {
        if (precioUnitario < 0 || cantidadArticulos < 0) {
            System.out.println("Error: Precio y cantidad no pueden ser negativos");
            return -1;
        }
        return precioUnitario * cantidadArticulos;
    }

    public static boolean esMayorDeEdad(int edadPersona) {
        if (edadPersona < 0) {
            System.out.println("Error: La edad no puede ser negativa");
            return false;
        }
        final int EDAD_MINIMA = 18;
        return edadPersona >= EDAD_MINIMA;
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        if (base < 0 || altura < 0) {
            System.out.println("Error: Base y altura no pueden ser negativas");
            return -1;
        }
        return base * altura;
    }

    public static double calcularSalarioSemanal(int horasTrabajadas, double tarifaPorHora) {
        if (horasTrabajadas < 0 || tarifaPorHora < 0) {
            System.out.println("Error: Horas y tarifa no pueden ser negativas");
            return -1;
        }
        final int HORAS_NORMALES = 40;
        final double FACTOR_EXTRAS = 1.5;
        
        if (horasTrabajadas <= HORAS_NORMALES) {
            return horasTrabajadas * tarifaPorHora;
        } else {
            int horasExtras = horasTrabajadas - HORAS_NORMALES;
            return (HORAS_NORMALES * tarifaPorHora) + (horasExtras * tarifaPorHora * FACTOR_EXTRAS);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== CÁLCULO DE PROMEDIO DE NOTAS ===");
        double promedio = calcularPromedioNotas(7.5, 8.2, 9.0);
        System.out.println("Promedio calculado: " + promedio + "\n");

        System.out.println("=== CÁLCULO DE TOTAL DE COMPRA ===");
        double totalCompra = calcularTotalCompra(15.5, 4);
        System.out.println("Total de la compra: " + totalCompra + "\n");

        System.out.println("=== VERIFICACIÓN DE MAYORÍA DE EDAD ===");
        boolean mayorEdad = esMayorDeEdad(22);
        System.out.println("¿Es mayor de edad? " + mayorEdad + "\n");

        System.out.println("=== CÁLCULO DE ÁREA DE RECTÁNGULO ===");
        double areaRectangulo = calcularAreaRectangulo(5.0, 3.5);
        System.out.println("Área del rectángulo: " + areaRectangulo + "\n");

        System.out.println("=== CÁLCULO DE SALARIO SEMANAL ===");
        double salario = calcularSalarioSemanal(45, 12.0);
        System.out.println("Salario semanal calculado: " + salario);
    }
}
