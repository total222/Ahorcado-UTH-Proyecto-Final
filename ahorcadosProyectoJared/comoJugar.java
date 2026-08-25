import javax.swing.*;
import java.awt.*;
public class comoJugar extends JPanel
{
    //===============================
    //COMPONENTES DE LA ESCENA
    //==============================
    private String texto = "¡Tienes que adivinar la palabra sin haber fallado! \n" +
    "\n 1. Si la letra está en la palabra, se mostrara la palabra mostrando las letras acertadas y signos en las letras que faltan por averiguar. \n"
    + "\n 2.Cada vez que se introduce una letra se bloquean las letras que has introducido anteriormente.\n" 
    + "\n 3.Si la letra no se encuentra en la palabra se suma un fallo. Según el número de fallos se mostrará el dibujo del ahorcado cada vez mas completo. \n"
    + "\n 4.Si introduces todas las letras de la palabra, te mostrará el número de intentos que has necesitado. \n"
    + "\n 5.Si produces 6 fallos, habrás perdido y se mostrará el dibujo del ahorcado completo.\n"
    +"\n 6.Cada palabra adivinada suma 100 puntos.\n" 
    + "\n 7. Cada que pierdas una partida, pierdes 50 puntos.\n"
    +"\n PREMIOS POR PUNTAJE: "
    + "\n 100 puntos: 100 lempiras \n 300 puntos: 500 lempiras \n 500 puntos: Viaje a Roatan \n 1000+ puntos: vehiculo Toyota RAV4";
    private JLabel titulo = new JLabel("¿Cómo jugar?");
    private JTextArea parrafo = new JTextArea(texto);
    private JPanel textPanel = new JPanel();
    private JButton btnrgs = new JButton("Regresar");
    
    public comoJugar() {//un constructor nomal
    añadirDetalles();
    }
    //Hacemos lo mismo de crear la escena en un metodo a parte 
    public void añadirDetalles() {
    setBackground(Estilos.FONDO_CLARO); //El mismo fondo...
    textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS)); //Alineacion vertical
    
    //==================
    //TITULOS Y PARRAFOS
    //==================
    titulo.setFont(Estilos.TITULO);
    titulo.setForeground(Estilos.TEXTO_NEGRO);
    titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    parrafo.setFont(Estilos.TEXTO);
    parrafo.setForeground(Estilos.TEXTO_NEGRO);
    parrafo.setBackground(Estilos.FONDO_CLARO);
    parrafo.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    parrafo.setPreferredSize(new Dimension(800, 700));
    parrafo.setMaximumSize(new Dimension(800, 700)); // útil con BoxLayout 
    parrafo.setEditable(false);
    parrafo.setLineWrap(true);      // Ajusta las líneas automáticamente
    parrafo.setWrapStyleWord(true); // No corta palabras
    //===================
    //BOTONES Y PANELES
    //===================
    btnrgs.setFont(Estilos.BOTON);
    btnrgs.setBackground(Estilos.FONDO_OSCURO);
    btnrgs.setForeground(Estilos.TEXTO_BLANCO);
    btnrgs.setAlignmentX(Component.CENTER_ALIGNMENT);
    btnrgs.setPreferredSize(new Dimension(200, 40));
    btnrgs.setMaximumSize(new Dimension(200, 40));
    
    textPanel.add(titulo);
    textPanel.add(Box.createVerticalStrut(20));
    textPanel.add(parrafo);
    textPanel.add(btnrgs);
    add(textPanel);
    //El evento...
    btnrgs.addActionListener(e -> {
    Ahorcado.mostrar(new FondoPanel());
    });
    }
}