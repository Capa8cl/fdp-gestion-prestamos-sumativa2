package biblioteca.logica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Logica {
    String nombreArchivo = "prestamos_libros.txt";
    String diasMayorMenor;
    String diasMayor = "Prestamo por mas de 15 dias.";
    String diasMenor = "Prestamo por 15 dias o menos.";

    // Registrar Préstamo
    public boolean registrarPrestamo(String tituloLibro, String diasPrestamo) {
        try {
            int diasPrestamoInt = Integer.parseInt(diasPrestamo);

            if (diasPrestamoInt <= 15) {
                diasMayorMenor = diasMenor;
            } else {
                diasMayorMenor = diasMayor;
            }

            try (FileWriter fw = new FileWriter(nombreArchivo, true);
                 BufferedWriter bw = new BufferedWriter(fw)) {

                bw.write(tituloLibro.trim() + ", " + diasPrestamoInt + ", " + diasMayorMenor);
                bw.newLine();

            }
            return true;
        } catch (NumberFormatException e) {
            return false;
        } catch (IOException e) {
            return false;
        }

    }

    // Historial Préstamos
    public boolean historialPrestamos(javax.swing.JTextArea area) {
        File validarArchivo = new File(nombreArchivo);

        area.setText("--- Resultados separados por coma (ej: Título, Días, Mayor o Menor a 15 días) ---\n");
        if (!validarArchivo.exists()) {
            area.setText("No existen registros de Préstamos.");
        }

        try (FileReader fr = new FileReader(nombreArchivo);
             BufferedReader br = new BufferedReader(fr)) {

            String lineaHistorial;

            boolean contenidoArchivo = false;

            while ((lineaHistorial = br.readLine()) != null) {
                area.append(lineaHistorial + "\n");
                contenidoArchivo = true;
            }

            if (!contenidoArchivo) {
                area.append("No existen registros de Préstamos.");
            }

            area.setCaretPosition(0);

            return true;
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            return false;
        }

    }


}
