import java.util.Scanner;
import java.util.Random;

public class MenuPrograma {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            // Mostrar Menú
            System.out.println("--- Menú de Opciones ---");
            System.out.println("1. Calcular IVA (21%)");
            System.out.println("2. Mostrar números pares");
            System.out.println("3. Generar número aleatorio");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            // Leer y validar opción
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                System.out.println("Entrada no válida. Por favor, introduce un número.");
                scanner.next(); // Limpiar la entrada
                opcion = -1;
                continue;
            }

            // Usar Switch para ejecutar la opción
            switch (opcion) {
                case 1:
                    // 1. Calcular IVA (21%)
                    System.out.println("--- Calcular IVA (21%) ---");
                    System.out.print("Introduce el precio sin IVA: ");
                    if (scanner.hasNextDouble()) {
                        double precioSinIVA = scanner.nextDouble();
                        double iva = 0.21;
                        double precioConIVA = precioSinIVA + (precioSinIVA * iva);
                        System.out.println("Precio total con IVA (21%): " + precioConIVA);
                        System.out.println();
                    } else {
                        System.out.println("Entrada no válida. Por favor, introduce un valor numérico para el precio.");
                        scanner.next();
                    }
                    break;

                case 2:
                    // 2. Mostrar números pares
                    System.out.println("--- Números Pares ---");
                    System.out.print("Introduce el número inicial del rango: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Entrada no válida.");
                        scanner.next();
                        break;
                    }
                    int inicio = scanner.nextInt();

                    System.out.print("Introduce el número final del rango: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Entrada no válida.");
                        scanner.next();
                        break;
                    }
                    int fin = scanner.nextInt();

                    if (inicio >= fin) {
                        System.out.println("El número inicial debe ser menor que el final.");
                    } else {
                        System.out.printf("Números pares entre " + inicio + " y " + fin +": ");

                        // Averiguar el primer número par
                        int i;
                        if (inicio % 2 == 0) {
                            i = inicio; // Si inicio es par, empezamos por ahí
                        } else {
                            i = inicio + 1; // Si inicio es impar, empezamos por el siguiente (+ 1)
                        }

                        // Recorrer el rango mostrando solo pares
                        for (; i <= fin; i += 2) {
                            System.out.print(i + (i + 2 <= fin ? ", " : ""));
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    // 3. Generar número aleatorio
                    System.out.println("--- Número Aleatorio ---");
                    System.out.print("Introduce el número inicial del rango: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Entrada no válida.");
                        scanner.next();
                        break;
                    }
                    int min = scanner.nextInt();

                    System.out.print("Introduce el número final del rango: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Entrada no válida.");
                        scanner.next();
                        break;
                    }
                    int max = scanner.nextInt();

                    if (min >= max) {
                        System.out.println("El rango inicial debe ser menor que el final.");
                    } else {
                        Random random = new Random();
                        // Genera un número entre 'min' (incluido) y 'max' (incluido)
                        // Formula: random.nextInt(max - min + 1) + min;
                        int numeroAleatorio = random.nextInt(max - min + 1) + min;
                        System.out.printf("El número aleatorio generado entre " + min + " y " + max + " es: " + numeroAleatorio);
                        System.out.println();

                    }
                    break;

                case 0:
                    // 0. Salir
                    System.out.println("¡Gracias por usar el programa!");
                    break;

                default:
                    // Opción no reconocida
                    System.out.println("Opción no válida. Por favor, elige una opción del menú.");
                    break;
            }

        } while (opcion != 0);

    }
}