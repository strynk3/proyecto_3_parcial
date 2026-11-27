package proyecto_3_parcial;

import java.util.Scanner;

public class proyecto_final_3_parcial {

    public static void borrar() {
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }

    public static String leerLinea(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Se terminó la entrada de datos.");
        }
        return scanner.nextLine().trim();
    }

    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            String entrada = leerLinea(scanner, mensaje);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    public static double leerDouble(Scanner scanner, String mensaje) {
        while (true) {
            String entrada = leerLinea(scanner, mensaje);
            try {
                double valor = Double.parseDouble(entrada);
                if (Double.isFinite(valor)) {
                    return valor;
                }
                System.out.println("El número debe ser finito.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número válido.");
            }
        }
    }

    public static double leerPositivo(Scanner scanner, String mensaje) {
        while (true) {
            double valor = leerDouble(scanner, mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El valor debe ser mayor que cero.");
        }
    }

    public static double leerNoNegativo(Scanner scanner, String mensaje) {
        while (true) {
            double valor = leerDouble(scanner, mensaje);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("El valor no puede ser negativo.");
        }
    }

    public static void pedir_cercado(Scanner scanner, double area, double perimetro) {
        double precioMetroCuadrado =
                leerNoNegativo(scanner, "Ingrese el precio por metro cuadrado: ");
        double precioCercado =
                leerNoNegativo(scanner, "Ingrese el precio por metro de cercado: ");

        double costoTerreno = area * precioMetroCuadrado;
        double costoCercado = perimetro * precioCercado;
        System.out.println("Costo del terreno: " + costoTerreno);
        System.out.println("Costo del cercado: " + costoCercado);
        System.out.println("Costo total: " + (costoTerreno + costoCercado));
    }

    public static void pedir_operaciones(Scanner scanner) {
        System.out.println("Ingrese las coordenadas de los tres vértices del triángulo:");
        double x1 = leerDouble(scanner, "Escriba el valor de x1: ");
        double y1 = leerDouble(scanner, "Escriba el valor de y1: ");
        double x2 = leerDouble(scanner, "Escriba el valor de x2: ");
        double y2 = leerDouble(scanner, "Escriba el valor de y2: ");
        double x3 = leerDouble(scanner, "Escriba el valor de x3: ");
        double y3 = leerDouble(scanner, "Escriba el valor de y3: ");

        double ladoA = distancia(x2, y2, x3, y3);
        double ladoB = distancia(x1, y1, x3, y3);
        double ladoC = distancia(x1, y1, x2, y2);
        operaciones_directas(scanner, ladoA, ladoB, ladoC);
    }

    public static double distancia(double x1, double y1, double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }

    public static void imprimir(double ladoA, double ladoB, double ladoC,
            double perimetro, double area) {
        System.out.println();
        System.out.println("El lado 'a' es equivalente a: " + ladoA + " unidades.");
        System.out.println("El lado 'b' es equivalente a: " + ladoB + " unidades.");
        System.out.println("El lado 'c' es equivalente a: " + ladoC + " unidades.");
        System.out.println("El perímetro del triángulo es de: " + perimetro + " unidades.");
        System.out.println("El área del triángulo es de: " + area + " unidades cuadradas.");
        System.out.println();
    }

    public static void pedir_datos_directos(Scanner scanner) {
        double lado1 = leerPositivo(scanner, "Escriba el valor de la base: ");
        double lado2 = leerPositivo(scanner, "Escriba el valor de un lado: ");
        double lado3 = leerPositivo(scanner, "Escriba el valor del último lado: ");
        operaciones_directas(scanner, lado1, lado2, lado3);
    }

    public static void operaciones_directas(Scanner scanner,
            double lado1, double lado2, double lado3) {
        if (!Double.isFinite(lado1) || !Double.isFinite(lado2) || !Double.isFinite(lado3)
                || lado1 <= 0 || lado2 <= 0 || lado3 <= 0
                || lado1 + lado2 <= lado3
                || lado1 + lado3 <= lado2
                || lado2 + lado3 <= lado1) {
            System.out.println("Las medidas no forman un triángulo válido.");
            return;
        }

        double perimetro = lado1 + lado2 + lado3;
        double semiperimetro = perimetro / 2;
        double area = Math.sqrt(semiperimetro * (semiperimetro - lado1)
                * (semiperimetro - lado2) * (semiperimetro - lado3));
        if (!Double.isFinite(perimetro) || !Double.isFinite(area) || area <= 0) {
            System.out.println("No se pudo calcular un área válida con esas medidas.");
            return;
        }

        double altura = 2 * area / lado1;
        imprimir(lado1, lado2, lado3, perimetro, area);
        System.out.println("La altura correspondiente a la base es: " + altura);
        pedir_cercado(scanner, area, perimetro);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcionPrincipal;

        do {
            System.out.println("Bienvenido a la calculadora");
            System.out.println("1) Triángulos");
            System.out.println("2) Cuadrado");
            System.out.println("3) Rectángulo");
            System.out.println("4) Círculo");
            System.out.println("0) Salir");
            opcionPrincipal = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcionPrincipal) {
                case 1:
                    System.out.println("Seleccionaste triángulos");
                    System.out.println("1) Usar coordenadas para calcular distancias euclidianas");
                    System.out.println("2) Usar medidas directas");
                    int metodoTriangulo = leerEntero(scanner, "Selecciona el método de cálculo: ");
                    if (metodoTriangulo == 1) {
                        pedir_operaciones(scanner);
                    } else if (metodoTriangulo == 2) {
                        pedir_datos_directos(scanner);
                    } else {
                        System.out.println("Método no válido.");
                    }
                    opcionPrincipal = preguntarVolver(scanner);
                    break;
                case 2:
                    Cuadrado.ejecutar(scanner);
                    opcionPrincipal = preguntarVolver(scanner);
                    break;
                case 3:
                    TerrenoRectangulo.procesamientoRectangulo(scanner);
                    opcionPrincipal = preguntarVolver(scanner);
                    break;
                case 4:
                    circle.ejecutar(scanner);
                    opcionPrincipal = preguntarVolver(scanner);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcionPrincipal != 0);
    }

    private static int preguntarVolver(Scanner scanner) {
        System.out.println("1) Volver al inicio");
        System.out.println("0) Salir");
        return leerEntero(scanner, "Selecciona una opción: ");
    }
}
