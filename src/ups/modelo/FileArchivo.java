package ups.modelo;

import java.io.File;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileArchivo implements Serializable {
    private File archivo;
    private JFileChooser jf;

    public FileArchivo() {
        jf = new JFileChooser();
    }

    // Método para escoger un directorio
    public String escogerDirectorio() {
        try {
            jf.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            jf.showDialog(null, "Seleccionar");
            return jf.getSelectedFile().toString();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para crear una carpeta
    public String guardarCarpeta(String nomCarpeta) {
        try {
            archivo = new File(jf.getSelectedFile(), nomCarpeta);
            archivo.mkdir();
            return "Carpeta creada correctamente.";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para borrar una carpeta
    public String borrarCarpeta() {
        try {
            archivo = jf.getSelectedFile();
            archivo.delete();
            return "Carpeta borrada correctamente.";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para guardar un archivo
    public String guardarArchivo(String nomArchivo, String contenido) {
        try {
            archivo = new File(jf.getSelectedFile(), nomArchivo + ".txt");
            try (PrintWriter escribirArchivo = new PrintWriter(archivo)) {
                escribirArchivo.write(contenido);
                escribirArchivo.close();
                return "Archivo guardado correctamente.";
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para borrar un archivo
    public String borrarArchivo() {
        try {
            archivo = jf.getSelectedFile();
            archivo.delete();
            return "Archivo borrado correctamente.";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para leer un archivo
    public String leerArchivo() {
        try {
            archivo = jf.getSelectedFile();
            StringBuilder contenido = new StringBuilder();
            try (Scanner teclado = new Scanner(archivo)) {
                while (teclado.hasNextLine()) {
                    contenido.append(teclado.nextLine()).append("\n");
                }
            }
            return contenido.toString();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para limpiar el contenido de un archivo
    public String limpiarArchivo() {
        try {
            archivo = jf.getSelectedFile();
            try (PrintWriter escribirArchivo = new PrintWriter(archivo)) {
                escribirArchivo.write("");
                escribirArchivo.close();
                return "Archivo limpiado correctamente.";
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Método para limpiar el contenido de una carpeta
    public String limpiarCarpeta() {
        try {
            archivo = jf.getSelectedFile();
            if (archivo.isDirectory()) {
                for (File file : archivo.listFiles()) {
                    file.delete();
                }
                return "Carpeta limpiada correctamente.";
            } else {
                return "Error: No es una carpeta.";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}

