import javax.swing.*;
import java.awt.*;
import java.awt.Font;

public class Detalles extends JPanel
{
    //========================
    //COMPONENTES DE LA ESCENA
    //========================
    private JPanel textPanel = new JPanel();
    private JLabel titulo = new JLabel("Detalles del juego");
    //Aqui ya usamos las constantes para que siempre se muestren con el valor segun lo que hicieramos en las partidas...
    private JLabel puntaje = new JLabel("Puntaje: " + datosGlobales.puntaje);
    private JLabel jugadasGanadas = new JLabel("Jugadas ganadas: " + datosGlobales.jugadasGanadas);
    private JLabel jugadasPerdidas = new JLabel("Jugadas perdidas: " + datosGlobales.jugadasPerdidas);
    private JButton btnrgs = new JButton("Regresar");
    
    public Detalles() { //El constructor...
    añadirDetalles(); 
    }
    //Este código podria estar en el constructor también
    //lo quese hace aqui ya esta explicado en el código de fondoPanel...
    public void añadirDetalles(){
    setBackground(Estilos.FONDO_CLARO); //Hacemos que el fondo sea casi transparente
    textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS)); //Definimos que los elementos textuales se vean vertical
    
    //=====================
    //TITULOS Y PARRAFOS
    //=====================
    titulo.setFont(Estilos.TITULO); 
    titulo.setForeground(Estilos.TEXTO_NEGRO);
    titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    puntaje.setFont(Estilos.TITULO);
    puntaje.setForeground(Estilos.TEXTO_NEGRO);
    puntaje.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    jugadasGanadas.setFont(Estilos.TITULO);
    jugadasGanadas.setForeground(Estilos.TEXTO_NEGRO);
    jugadasGanadas.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    jugadasPerdidas.setFont(Estilos.TITULO);
    jugadasPerdidas.setForeground(Estilos.TEXTO_NEGRO);
    jugadasPerdidas.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    //========================
    //      BOTONES
    //=======================
    btnrgs.setFont(Estilos.BOTON);
    btnrgs.setBackground(Estilos.FONDO_OSCURO);
    btnrgs.setForeground(Estilos.TEXTO_BLANCO);
    btnrgs.setAlignmentX(Component.CENTER_ALIGNMENT);
    btnrgs.setPreferredSize(new Dimension(200, 40));
    btnrgs.setMaximumSize(new Dimension(200, 40));
    
    textPanel.add(titulo);
    textPanel.add(Box.createVerticalStrut(75));
    textPanel.add(puntaje);
    textPanel.add(Box.createVerticalStrut(75));
    textPanel.add(jugadasGanadas);
    textPanel.add(Box.createVerticalStrut(75));
    textPanel.add(jugadasPerdidas);
    textPanel.add(Box.createVerticalStrut(75));
    textPanel.add(btnrgs);
    
    add(textPanel);
    //Nomas el evento
    btnrgs.addActionListener(e -> {
    Ahorcado.mostrar(new FondoPanel()); //Creamos nuevas instancias
    });
    
    }
    
}