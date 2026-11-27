package proyecto_3_parcial;

import java.util.Scanner;

public class TerrenoRectangulo {

    public static void main(String[] args) {
        procesamientoRectangulo(new Scanner(System.in));
    }

    public static double procesamientoRectangulo(Scanner scanner) {
        int opcion = mostrarSubmenu(scanner);
        double[] dimensiones;
        if (opcion == 1) {
            dimensiones = obtenerDimensionesPorCoordenadas(scanner);
        } else if (opcion == 2) {
            dimensiones = obtenerDimensionesDirectas(scanner);
        } else {
            System.out.println("Opción inválida.");
            return 0.0;
        }

        if (dimensiones == null) {
            return 0.0;
        }

        double base = dimensiones[0];
        double altura = dimensiones[1];
        double area = calcularAreaRectangulo(base, altura);
        double perimetro = calcularPerimetroRectangulo(base, altura);
        if (!Double.isFinite(area) || !Double.isFinite(perimetro)) {
            System.out.println("Las dimensiones producen un resultado fuera del rango numérico.");
            return 0.0;
        }
        mostrarResultados(base, altura, area, perimetro);
        proyecto_final_3_parcial.pedir_cercado(scanner, area, perimetro);
        return area;
    }

    public static int mostrarSubmenu(Scanner scanner) {
        System.out.println("------ Submenú de opciones ------");
        System.out.println("1. Coordenadas cartesianas de vértices opuestos");
        System.out.println("2. Dimensiones lineales directas");
        return proyecto_final_3_parcial.leerEntero(scanner, "Seleccione una opción (1 o 2): ");
    }

    public static double[] obtenerDimensionesPorCoordenadas(Scanner scanner) {
        System.out.println("\n---- COORDENADAS CARTESIANAS ----");
        System.out.println("Ingrese vértices opuestos de un rectángulo alineado con los ejes.");
        double x1 = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese X1: ");
        double y1 = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese Y1: ");
        double x2 = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese X2: ");
        double y2 = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese Y2: ");

        double base = Math.abs(x2 - x1);
        double altura = Math.abs(y2 - y1);
        if (!Double.isFinite(base) || !Double.isFinite(altura) || base == 0 || altura == 0) {
            System.out.println("Las coordenadas ingresadas no forman un rectángulo válido.");
            return null;
        }
        return new double[]{base, altura};
    }

    public static double[] obtenerDimensionesDirectas(Scanner scanner) {
        System.out.println("\n---- DIMENSIONES LINEALES DIRECTAS ----");
        double base = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese la base: ");
        double altura = proyecto_final_3_parcial.leerDouble(scanner, "Ingrese la altura: ");
        if (base <= 0 || altura <= 0) {
            System.out.println("La base y la altura deben ser mayores que cero.");
            return null;
        }
        return new double[]{base, altura};
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double calcularPerimetroRectangulo(double base, double altura) {
        return 2 * (base + altura);
    }

    public static void mostrarResultados(double base, double altura, double area, double perimetro) {
        System.out.println("\n---- RESULTADOS ----");
        System.out.println("El área del terreno rectangular es: " + area);
        System.out.println("El perímetro del terreno rectangular es: " + perimetro);
    }
}
