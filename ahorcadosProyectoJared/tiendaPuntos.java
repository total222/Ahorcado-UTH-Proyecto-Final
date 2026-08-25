import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class tiendaPuntos extends JPanel {

    //===============================
    //COMPONENTES DE LA ESCENA
    //==============================
    String[] nombres = {
            "100 lempiras",
            "500 lempiras",
            "Viaje a Roatán",
            "Toyota RAV4"
    };

    String[] imagenes = {
            "dinero1.png",
            "dinero2.png",
            "roa.jpg",
            "toyota.jpg"
    };

    int[] precios = {100, 500, 1000, 2000};
    
    JLabel titulo = new JLabel("Premios");
    JLabel[] imagen = new JLabel[4];
    JLabel[] titulos = new JLabel[4];
    JButton[] btnCn = new JButton[4];
    JButton btnrgs = new JButton("Regresar");
    JPanel panelNorte = new JPanel();
    JPanel panelGrid = new JPanel();

    public tiendaPuntos() {
        inicializarTienda();
    }
    //Separamos como todo...
    public void inicializarTienda() {
        //Definimos la alineacion vertical
        panelNorte.setLayout(new BoxLayout(panelNorte, BoxLayout.Y_AXIS));
        //Creamos la grilla
        panelGrid.setLayout(new GridLayout(2, 2, 20, 20));
        panelGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); //Creamos bordes en cada celda
        
        
        //==============
        //  TITULOS
        //============
        titulo.setFont(Estilos.TITULO); //Configurando tipografia...
        titulo.setBackground(Estilos.FONDO_TRANSPARENTE); 
        titulo.setForeground(Estilos.TEXTO_NEGRO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT); //Define que el texto debe estar centrado en X.
        //========
        //BOTONES
        //=======
        btnrgs.setFont(Estilos.BOTON);
        btnrgs.setBackground(Estilos.FONDO_OSCURO);
        btnrgs.setForeground(Estilos.TEXTO_BLANCO);
        btnrgs.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Este es el evento para regresarse
        btnrgs.addActionListener(e -> {
        Ahorcado.mostrar(new FondoPanel());
        });
        
    //=================
    //LOGICA DE LA ESCENA
    //====================
    ActionListener evento = e -> { //Logica de la tienda

    JButton boton = (JButton) e.getSource(); //Obtenemos al boton presionado

    for (int i = 0; i < btnCn.length; i++) { //Recorremos todos los botones

        if (boton == btnCn[i]) { //Vemos cual fue presionado

            
            if (datosGlobales.premioCanjeado[i]) { //Si uno de los booleanos es TRUE

                JOptionPane.showMessageDialog(//Le tiramos un mensaje para decirle que ya esta canjeado
                        null,
                        "Este premio ya fue canjeado.",
                        "Premio no disponible",
                        JOptionPane.WARNING_MESSAGE
                );

                return; //Retornamos
            }


            // Verificar puntos suficientes
            if (datosGlobales.puntaje < precios[i]) { //Si el puntaje es menor al precio actual

                JOptionPane.showMessageDialog( //Tira un mensaje de error y retorna luego
                        null,
                        "No tienes suficientes puntos.\n"
                        + "Necesitas: " + precios[i] + " puntos.",
                        "Puntos insuficientes",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }


            // Restar puntos
            datosGlobales.puntaje -= precios[i]; //Si todo va bien, solo restamos xd


            // Marcar SOLO este premio como canjeado
            datosGlobales.premioCanjeado[i] = true;

            //Se muestra el mensaje positivo
            JOptionPane.showMessageDialog(
                    null,
                    "¡Canjeaste: " + nombres[i] + "!\n"
                    + "Puntos restantes: " + datosGlobales.puntaje,
                    "Canje exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );


            break;//Cerramos el ciclo...
        }
    }
    };

        for (int i = 0; i < 4; i++) {
            //==============
            //INICIALIZANDO
            //==============
            JPanel premio = new JPanel();
            premio.setLayout(new BoxLayout(premio, BoxLayout.Y_AXIS));
            premio.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            premio.setBackground(Color.WHITE);

            //================
            //  IMAGENES
            //===============
            ImageIcon icono = new ImageIcon(
                    "C:/Users/jared/Downloads/ahorcadosProyectoJared/" + imagenes[i]); //Si no funciona, cabie la ruta de la imagen!!!!

            Image img = icono.getImage().getScaledInstance(
                    180, 140, Image.SCALE_SMOOTH);

            imagen[i] = new JLabel(new ImageIcon(img));
            imagen[i].setAlignmentX(Component.CENTER_ALIGNMENT);

            //====================
            //SUBTITULOS Y TITULOS
            //====================
            titulos[i] = new JLabel(nombres[i]);
            titulos[i].setFont(Estilos.TITULO);
            titulos[i].setForeground(Estilos.TEXTO_NEGRO);
            titulos[i].setAlignmentX(Component.CENTER_ALIGNMENT);

            
            JLabel precio = new JLabel(precios[i] + " puntos");
            precio.setFont(Estilos.TEXTO);
            precio.setAlignmentX(Component.CENTER_ALIGNMENT);

            //============
            //BOTONES
            //============
            btnCn[i] = new JButton("CANJEAR");
            if (datosGlobales.premioCanjeado[i]) {
            btnCn[i].setEnabled(false);
            }
            btnCn[i].setFont(Estilos.BOTON);
            btnCn[i].setBackground(Estilos.BOTON_SECUNDARIO);
            btnCn[i].setForeground(Estilos.TEXTO_BLANCO);
            btnCn[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            btnCn[i].addActionListener(evento);
            //========================
            // AGREGAR COMPONENTES
            //========================
            premio.add(Box.createVerticalStrut(10));
            premio.add(imagen[i]);
            premio.add(Box.createVerticalStrut(10));
            premio.add(titulos[i]);
            premio.add(Box.createVerticalStrut(5));
            premio.add(precio);
            premio.add(Box.createVerticalGlue());
            premio.add(btnCn[i]);
            premio.add(Box.createVerticalStrut(10));

            panelGrid.add(premio);
        }
        
        panelNorte.add(titulo);
        panelNorte.add(panelGrid);
        panelNorte.add(btnrgs);
        add(panelNorte);
        

}
        
    
}