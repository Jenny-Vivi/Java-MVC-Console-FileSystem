package ups.controlador;

import ups.modelo.FileArchivo;
import ups.vista.MenuVista;

public class ArchivoControlador {
    private final FileArchivo archivo;
    private final MenuVista vista;

    public ArchivoControlador(FileArchivo archivo, MenuVista vista) {
        this.archivo = archivo;
        this.vista = vista;
    }

    // Método para iniciar la aplicación
    public void iniciar() {
        boolean running = true;
        while (running) {
            vista.mostrarMenu();
            String opcion = vista.leerOpcion();

            switch (opcion) {
                case "1":
                    vista.mostrarMensaje("Ingrese el nombre de la carpeta:");
                    String nomCarpeta = vista.leerEntrada();
                    vista.mostrarMensaje(archivo.guardarCarpeta(nomCarpeta));
                    break;
                case "2":
                    vista.mostrarMensaje(archivo.borrarCarpeta());
                    break;
                case "3":
                    vista.mostrarMensaje("Ingrese el nombre del archivo:");
                    String nomArchivo = vista.leerEntrada();
                    vista.mostrarMensaje("Ingrese el contenido del archivo:");
                    String contenido = vista.leerEntrada();
                    vista.mostrarMensaje(archivo.guardarArchivo(nomArchivo, contenido));
                    break;
                case "4":
                    vista.mostrarMensaje(archivo.borrarArchivo());
                    break;
                case "5":
                    vista.mostrarMensaje(archivo.leerArchivo());
                    break;
                case "6":
                    vista.mostrarMensaje(archivo.escogerDirectorio());
                    break;
                case "7":
                    vista.mostrarMensaje(archivo.limpiarArchivo());
                    break;
                case "8":
                    vista.mostrarMensaje(archivo.limpiarCarpeta());
                    break;
                case "9":
                    running = false;
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        }
    }
}