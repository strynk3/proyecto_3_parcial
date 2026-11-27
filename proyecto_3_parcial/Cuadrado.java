package proyecto_3_parcial;

import java.util.Scanner;

public class Cuadrado {

    public static void main(String[] args) {
        ejecutar(new Scanner(System.in));
    }

    public static void ejecutar(Scanner leer) {
        System.out.println("Seleccionaste el cuadrado para calcular el costo de su terreno y cercado.");
        System.out.println("Seleccione como desea calcular:");
        System.out.println("1. Mediante el lado");
        System.out.println("2. Mediante coordenadas de dos vértices opuestos (la diagonal)");

        int opcion = proyecto_final_3_parcial.leerEntero(leer, "Opción: ");
        double lado;

        switch (opcion) {
            case 1:
                lado = obtenerLado(leer);
                break;
            case 2:
                lado = obtenerLadoCoordenadas(leer);
                break;
            default:
                System.out.println("Opción no válida.");
                return;
        }

        double area = calcularArea(lado);
        double perimetro = calcularPerimetro(lado);
        if (!Double.isFinite(area) || !Double.isFinite(perimetro)) {
            System.out.println("Las dimensiones producen un resultado fuera del rango numérico.");
            return;
        }
        System.out.println("Área del cuadrado: " + area);
        System.out.println("Perímetro del cuadrado: " + perimetro);
        proyecto_final_3_parcial.pedir_cercado(leer, area, perimetro);
    }

    public static double obtenerLado(Scanner leer) {
        return proyecto_final_3_parcial.leerPositivo(leer, "Ingrese el tamaño del lado: ");
    }

    public static double obtenerLadoCoordenadas(Scanner leer) {
        while (true) {
            System.out.println("Ingrese dos vértices opuestos del cuadrado (extremos de la diagonal):");
            double x1 = proyecto_final_3_parcial.leerDouble(leer, "Ingrese x1: ");
            double y1 = proyecto_final_3_parcial.leerDouble(leer, "Ingrese y1: ");
            double x2 = proyecto_final_3_parcial.leerDouble(leer, "Ingrese x2: ");
            double y2 = proyecto_final_3_parcial.leerDouble(leer, "Ingrese y2: ");

            double diagonal = Math.hypot(x2 - x1, y2 - y1);
            double lado = diagonal / Math.sqrt(2);
            if (Double.isFinite(lado) && lado > 0) {
                return lado;
            }
            System.out.println("Las coordenadas deben ser distintas y formar una diagonal finita.");
        }
    }

    public static double calcularArea(double lado) {
        return lado * lado;
    }

    public static double calcularPerimetro(double lado) {
        return lado * 4;
    }
}
