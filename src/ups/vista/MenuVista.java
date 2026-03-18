package ups.vista;

import java.util.Scanner;

public class MenuVista {
    private final Scanner scanner;

    public MenuVista() {
        scanner = new Scanner(System.in);
    }

    // Método para mostrar las opciones del menú
    public void mostrarMenu() {
        System.out.println("Seleccione una opción:");
        System.out.println("1. Crear carpeta");
        System.out.println("2. Borrar carpeta");
        System.out.println("3. Guardar archivo");
        System.out.println("4. Borrar archivo");
        System.out.println("5. Leer archivo");
        System.out.println("6. Seleccionar directorio");
        System.out.println("7. Limpiar contenido del archivo");
        System.out.println("8. Limpiar contenido de la carpeta");
        System.out.println("9. Salir");
        System.out.print("Opción: ");
    }

    // Método para leer la opción del usuario
    public String leerOpcion() {
        return scanner.nextLine();
    }

    // Método para leer la entrada del usuario
    public String leerEntrada() {
        return scanner.nextLine();
    }

    // Método para mostrar mensajes
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}