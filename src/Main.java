import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║       ÁRBOL B - MENÚ         ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("\nIngresa el GRADO del árbol B (mínimo 2): ");
        int grado = scanner.nextInt();

        while (grado < 2) {
            System.out.print("El grado debe ser al menos 2. Ingresa de nuevo: ");
            grado = scanner.nextInt();
        }

        ArbolB arbol = new ArbolB(grado);
        System.out.println("\n✓ Árbol B de grado " + grado + " creado.");
        System.out.println("  Cada nodo tendrá entre " + (grado - 1) + " y " + (2 * grado - 1) + " claves.\n");

        int opcion;

        do {
            System.out.println("\n┌─────────────────────────────┐");
            System.out.println("│  1. Insertar una clave      │");
            System.out.println("│  2. Eliminar una clave      │");
            System.out.println("│  3. Buscar una clave        │");
            System.out.println("│  4. Mostrar el árbol        │");
            System.out.println("│  0. Salir                   │");
            System.out.println("└─────────────────────────────┘");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la clave a insertar: ");
                    int claveInsertar = scanner.nextInt();
                    arbol.insertar(claveInsertar);
                    System.out.println("✓ Clave " + claveInsertar + " insertada.");
                    break;
                case 2:
                    System.out.print("Ingresa la clave a eliminar: ");
                    int claveEliminar = scanner.nextInt();
                    arbol.eliminar(claveEliminar);
                    System.out.println("✓ Operación de eliminación completada.");
                    break;
                case 3:
                    System.out.print("Ingresa la clave a buscar: ");
                    int claveBuscar = scanner.nextInt();
                    Nodo resultado = arbol.buscar(arbol.raiz, claveBuscar);
                    if (resultado != null) {
                        System.out.println("✓ La clave " + claveBuscar + " SÍ existe en el árbol.");
                    } else {
                        System.out.println("✗ La clave " + claveBuscar + " NO existe en el árbol.");
                    }
                    break;
                case 4:
                    System.out.println("\n── Estado actual del árbol ──");
                    arbol.mostrar();
                    break;
                case 0:
                    System.out.println("\n¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}