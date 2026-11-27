package proyecto_3_parcial;

import java.util.Scanner;

public class circle {

    public static double radio_euclidiana(double x1, double y1, double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }

    public static double area_euclidiana(double x1, double y1, double x2, double y2) {
        double radio = radio_euclidiana(x1, y1, x2, y2);
        return Math.PI * Math.pow(radio, 2);
    }

    public static double perimetro_euclidiana(double x1, double y1, double x2, double y2) {
        double radio = radio_euclidiana(x1, y1, x2, y2);
        return 2 * Math.PI * radio;
    }

    public static double radio_directa(double radio) {
        return radio;
    }

    public static double area_directa(double radio) {
        return Math.PI * Math.pow(radio_directa(radio), 2);
    }

    public static double perimetro_directa(double radio) {
        return 2 * Math.PI * radio_directa(radio);
    }

    public static void main(String[] args) {
        ejecutar(new Scanner(System.in));
    }

    public static void ejecutar(Scanner leer) {
        System.out.println("Seleccione el método de cálculo:");
        System.out.println("1. Área y perímetro mediante coordenadas");
        System.out.println("2. Área y perímetro mediante radio directo");
        int opcion = proyecto_final_3_parcial.leerEntero(leer, "Opción: ");
        double radio;

        switch (opcion) {
            case 1:
                System.out.println("Ingrese el centro y un punto sobre la circunferencia:");
                double x1 = proyecto_final_3_parcial.leerDouble(leer, "Coordenada x del centro: ");
                double y1 = proyecto_final_3_parcial.leerDouble(leer, "Coordenada y del centro: ");
                double x2 = proyecto_final_3_parcial.leerDouble(leer, "Coordenada x del punto en la circunferencia: ");
                double y2 = proyecto_final_3_parcial.leerDouble(leer, "Coordenada y del punto en la circunferencia: ");
                radio = radio_euclidiana(x1, y1, x2, y2);
                if (!Double.isFinite(radio) || radio <= 0) {
                    System.out.println("El centro y el punto de la circunferencia deben ser distintos.");
                    return;
                }
                break;
            case 2:
                radio = proyecto_final_3_parcial.leerPositivo(leer,
                        "Ingrese el radio del terreno circular: ");
                break;
            default:
                System.out.println("Opción no válida.");
                return;
        }

        double area = area_directa(radio);
        double perimetro = perimetro_directa(radio);
        if (!Double.isFinite(area) || !Double.isFinite(perimetro)) {
            System.out.println("El radio produce un resultado fuera del rango numérico.");
            return;
        }
        System.out.println("Área del terreno circular: " + area);
        System.out.println("Perímetro del terreno circular: " + perimetro);
        proyecto_final_3_parcial.pedir_cercado(leer, area, perimetro);
    }
}
