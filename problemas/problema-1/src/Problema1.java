/*
 * Problema 1: Modulo geometrico-vectorial
 *
 * Proposito:
 *   Dados dos puntos P1(x1, y1) y P2(x2, y2) en un plano cartesiano 2D,
 *   calcula la variacion de posicion en cada eje (incrementos) y la
 *   magnitud del vector resultante, es decir, la distancia entre ambos puntos.
 *
 * Entradas:
 *   x1, y1: coordenadas del punto inicial P1.
 *   x2, y2: coordenadas del punto final P2.
 *   Son numeros reales; los decimales se escriben con punto (por ejemplo 2.5).
 *
 * Salidas:
 *   Delta x = x2 - x1
 *   Delta y = y2 - y1
 *   Magnitud d = raiz((Delta x)^2 + (Delta y)^2)
 */
import java.util.Locale;
import java.util.Scanner;

public class Problema1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Se fija el formato numerico para que el punto sea el separador decimal.
        entrada.useLocale(Locale.US);

        System.out.println("=== Modulo geometrico-vectorial ===");
        System.out.println("Ingresa las coordenadas (usa punto para los decimales).");

        // Entrada de datos: punto inicial P1 y punto final P2.
        double x1 = leerNumero(entrada, "x1 (punto inicial P1): ");
        double y1 = leerNumero(entrada, "y1 (punto inicial P1): ");
        double x2 = leerNumero(entrada, "x2 (punto final P2):   ");
        double y2 = leerNumero(entrada, "y2 (punto final P2):   ");

        // Incrementos en cada eje (variacion de posicion).
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;

        // Teorema de Pitagoras sobre el triangulo rectangulo formado por los incrementos.
        double magnitud = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

        // Salida de resultados.
        System.out.println();
        System.out.println("Resultados:");
        System.out.printf(Locale.US, "Delta x   = %.4f%n", deltaX);
        System.out.printf(Locale.US, "Delta y   = %.4f%n", deltaY);
        System.out.printf(Locale.US, "Magnitud d = %.4f%n", magnitud);

        entrada.close();
    }

    /**
     * Pide un numero real al usuario y lo vuelve a pedir mientras el valor
     * escrito no sea valido.
     */
    private static double leerNumero(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextDouble()) {
                return entrada.nextDouble();
            }
            System.out.println("Valor no valido. Escribe un numero, por ejemplo 3 o -2.5");
            entrada.next(); // descarta el valor incorrecto
        }
    }
}