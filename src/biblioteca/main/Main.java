//
// Actividad Sumativa 2
// Consultando datos almacenados en archivos de texto
// Fabrizio Fernandini
//
// *** BIBLIOGRAFÍA Y REFERENCIAS ***
// - INTERFAZ GRÁFICA DE USUARIO | TodoCode https://www.youtube.com/watch?v=Fc4uFeMXBS8
// - Como usar el CardLayout en modo desing netbeans | Brayan RFr https://www.youtube.com/watch?v=aq0QPYmU_dE
// - ¿Cómo Utilizar el ShowConfirmDialog? | Java | HunterTech https://www.youtube.com/watch?v=CMz4E6BsKnk
// - Manejo de Archivos con Java (Clase File) | Curso Java # 41 | UskoKruM2010 https://www.youtube.com/watch?v=NNh4cab-a5E
// - Cómo cambiar el ícono de un JFrame ➤ Java ☕ NetBeans ✅ [L-Code] | L-Code https://www.youtube.com/watch?v=r9QwnpL8e9o
// - Cómo Colocar Imágenes en tu JFrame Java ☕ | JPanel y JLabel 💻 | L-Code https://www.youtube.com/watch?v=wdoiH4c44pA
//

package biblioteca.main;

import biblioteca.gui.VentanaPrestamos;

public class Main {

    public static void main(String[] args) {
        VentanaPrestamos pantallaPrestamos = new VentanaPrestamos();
        pantallaPrestamos.setVisible(true);
        pantallaPrestamos.setLocationRelativeTo(null);

    }
}
