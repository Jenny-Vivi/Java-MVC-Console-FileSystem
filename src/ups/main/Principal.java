package ups.main;
/*@autor Viviana Carchi
 * 
 */

import ups.controlador.ArchivoControlador;
import ups.modelo.FileArchivo;
import ups.vista.MenuVista;

public class Principal {
    public static void main(String[] args) {
        FileArchivo archivo = new FileArchivo();
        MenuVista vista = new MenuVista();
        ArchivoControlador controlador = new ArchivoControlador(archivo, vista);
        controlador.iniciar();
    }
}