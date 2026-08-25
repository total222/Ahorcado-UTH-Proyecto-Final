import javax.swing.*;
import java.awt.*;

public class menuPrincipal extends JFrame {
 
    //Este es el constructor
    public menuPrincipal() {
        setTitle("Ahorcado");  //Titutlo
        setSize(1300, 900); //Tamaño de la ventana. X = 900, Y = 600
        setLocationRelativeTo(null); //Calcula el centro en base a las dimensiones 900 y 600.
        setResizable(false); // Quita el botón de maximizar
        // Panel con soporte para imagen de fondo
    } 
    
}
