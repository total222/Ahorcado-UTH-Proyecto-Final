import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Arrays;
public class partida extends JPanel {
    //=========================
    //COMPONENTES DE LA ESCENA
    ////=======================
    private JLabel titulo = new JLabel("Adivina la palabra!");
    private JLabel intentos = new JLabel("Intentos: " + datosGlobales.intentos);

    private JPanel panelNorte = new JPanel();
    private JPanel panelCentro = new JPanel();
    private JPanel panelEste = new JPanel();
    private JPanel panelSur = new JPanel();
    private JPanel sur1 = new JPanel();
    private JPanel sur2 = new JPanel();

    private JButton[] teclas = new JButton[27]; //creamos tantos porque son las teclas
    private String letras = "a,b,c,d,e,f,g,h,i,j,k,l,m,n,ñ,o,p,q,r,s,t,u,v,w,x,y,z"; //Hacemos un abecedario
    private String[] abecedario = letras.split(","); //Las ponemos en un arreglo
    
    private JPanel contenedor = new JPanel(new FlowLayout(FlowLayout.CENTER)); //Contenedor para las teclas. Centramos
    private JPanel verticalContenedor = new JPanel(); //Un panel para mostrar todo vertical
    private String palabraCompleta = datosGlobales.palabras[datosGlobales.n]; //Obtenemos la palabra
    //En un arreglo, la convertimos en arreglo de caracteres
    private char[] palabra = 
            palabraCompleta
            .toCharArray();

    private char[] visible = new char[palabra.length];//esto es lo que se mostrara como "_ _ _"

    private JLabel lblPalabra = new JLabel(); //Aqui va a ir visibke
    
    private int contador = 0; //Hacemos un contador de intentos generales...

    private PanelAhorcado ahorcado = new PanelAhorcado(); //Aqui creamos nuestro panel del dibujito
    public partida() {
        crearPartida();
    }
    //Volvemos a separar como siempre
    public void crearPartida() {

        setLayout(new BorderLayout()); //Decimos a ESTE panel que use un BorderLayout
        
        //========================
        //CONFIG. PANEL
        //========================
        panelNorte.setLayout(new FlowLayout(FlowLayout.CENTER)); //Ponemos el panel superior centrado
        sur1.setLayout(new FlowLayout(FlowLayout.LEFT)); //Al panel del sur a la izquierda
        sur2.setLayout(new FlowLayout(FlowLayout.RIGHT)); //Al panel sur 2 a la derecha
        ahorcado.setPreferredSize(new Dimension(300, 250)); //Configuramos nuestro tamaño del panel ahorcado
        panelCentro.setPreferredSize(new Dimension(500, 350)); //Tambien de los otros paneles
        panelCentro.setLayout(new GridLayout(4, 7, 10, 10)); //Creamos la grilla. 4 columnas 7 filas y 10px de distancia

        verticalContenedor.setLayout(new BoxLayout(verticalContenedor, BoxLayout.Y_AXIS)); // lo hacemos vertical
        
        //========================
        //TITULOS Y PARRAFOS
        //========================
        titulo.setFont(Estilos.TITULO);
        titulo.setForeground(Estilos.TEXTO_NEGRO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        intentos.setFont(Estilos.TITULO);
        intentos.setForeground(Estilos.TEXTO_NEGRO);
        
        //Añadimos a los paneles principales los secundarios o los componentes
        panelNorte.add(titulo);
        sur1.add(intentos);
        sur2.add(ahorcado);
        panelSur.add(sur1);
        panelSur.add(sur2);

       
        for (int i = 0; i < visible.length; i++) {
            visible[i] = '_'; //Llenamos con  _ _ _
        }
        //Aqui cargamos la palabra visible al JLabel con un metodo
        cargarPalabra();
        //Creamos el tablero y lo demas
        crearTablero();
        //Añadimos lo restante a la escena
        verticalContenedor.add(Box.createVerticalStrut(30)); //Esto es espacio vacio como en fondoPanel
        verticalContenedor.add(lblPalabra);
        verticalContenedor.add(Box.createVerticalStrut(50));
        verticalContenedor.add(contenedor);
        //Añadimos al principal
        add(panelNorte, BorderLayout.NORTH);
        add(verticalContenedor, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    public void cargarPalabra() {
        //Hacemos el Builder.
        //Nos permite hacer vrios metodos para manejar caracteres
        StringBuilder sb = new StringBuilder();

        for (char c : visible) { //Añadimos al builder cada cosa de visible
            sb.append(c).append(" "); //Metodo añadir. Ponemos la palabra y un espacio asi: _ _ _
        }

        lblPalabra.setText(sb.toString()); //Lo añadimos, pero antes lo convertimos a String
        lblPalabra.setFont(Estilos.TITULO); //Aqui solo estilizamos..
        lblPalabra.setForeground(Estilos.TEXTO_NEGRO);
        lblPalabra.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void crearTablero() {
        //===================
        //LOGICA PRINCIPAL
        //=================
        ActionListener evento = e -> {

            JButton boton = (JButton) e.getSource(); //Obtenemos el boton actual..
            char letra = boton.getText().charAt(0); //Obtenemos su texto... 
            boolean encontrada = false; //Supongamos que no hemos encontrado coincidencias
            contador++; //Aumentamos los intentos generales!!!
            for (int i = 0; i < palabra.length; i++) { //Recorremos la palabra
                if (palabra[i] == letra) { //Si es la letra
                    visible[i] = letra; //Reemplazamos en visible. Recordemos que tienen el mismo tamaño!!!
                    encontrada = true; //Lo encontramos!!!!!!!!!!!
                    //Recordemos que esto existe 27 veces...
                }
            }
            
            cargarPalabra(); //Actualizamos. O sea, llamamos al metodo otra vez para que se muestre
            //Los cambios aplicados aqui.
            
            if(!encontrada) { //Si encontrado es falso..
            datosGlobales.intentos--; //Disminuimos!!
            int error = 6 - datosGlobales.intentos; //Restamos a 6(oportunidades) lo intentos: 6 - intentos
            ahorcado.Errores(error); //Lo definimos 
            intentos.setText("Intentos: " + datosGlobales.intentos); //Actualizamos
            //Asi que, la primera es 1, luego 2, luego 3, luego 4, luego 5
            //Esto cumple con la logica de mostrar cada parte del cuerpo!!!
            }
            
            if(datosGlobales.intentos == 0) { //Si llega a 0(oportunidades)
            datosGlobales.jugadasPerdidas++; //Aumentamos derrotas
                
            if(datosGlobales.puntaje>0) //Si puntaje es mayor que 0. Asi evitamos puntaje < 0
            datosGlobales.puntaje -= 50; //Restamos
            //MOstramos un mensjae
            JOptionPane.showMessageDialog(null, "Haz perdido la partida!!!!" + "\nLa palabra es: " 
            + palabraCompleta +  "\n Perdiste:  " + 50 + " puntos" ,"Fin de partida", JOptionPane.ERROR_MESSAGE);
            finalPartida(); //Llamamos al final de la partida
            }
            if(Arrays.equals(visible, palabra)){ //Si visible es igual a palabra. Se necesita la biblioteca de arrays
            datosGlobales.jugadasGanadas++; //Aumentamos victorias
            datosGlobales.puntaje += 100; //aumentamos puntaje
            //Mostramos mensaje
            JOptionPane.showMessageDialog(null, "Haz ganado la partida!!!!" + "\n Tu numero de intentos fue de: " + contador + "\n Ganaste: " + 100 + " puntos"
            , "Fin de partida", JOptionPane.INFORMATION_MESSAGE);
            finalPartida(); //Llamamos final de la partida
            }


            boton.setEnabled(false); //Desactivamos el boton para que no repita letras inintencionadamente
        };
        
        //Creamos cada boton
        for (int i = 0; i < teclas.length; i++) {

            teclas[i] = new JButton(abecedario[i]);

            teclas[i].setFont(Estilos.BOTON);
            teclas[i].setBackground(Estilos.FONDO_OSCURO);
            teclas[i].setForeground(Estilos.TEXTO_BLANCO);

            teclas[i].addActionListener(evento); //Le añadimos el evento invididualmente

            panelCentro.add(teclas[i]); //Añadimos al panel de grilla
        }

        contenedor.add(panelCentro); //Lo ponemos al contenedor para tener un tamaño personalizado y mas pequeño
    }
    public void finalPartida() {
    //Creamos un Pane de confirmacion de reintentar o no
    int respuesta = JOptionPane.showConfirmDialog(
    null,
    "Seguir jugando?\n"+"Puntaje Actual : " + datosGlobales.puntaje + "\n Jugadas ganadas: " + datosGlobales.jugadasGanadas + "\n Jugadas Perdidas " + datosGlobales.jugadasPerdidas,
    "Fin de partida",
    JOptionPane.YES_NO_OPTION
    );
    datosGlobales.intentos = 6; //igual reinicio los intentos
    contador = 0; //Reiniciamos intentos generales
    if (respuesta == JOptionPane.YES_OPTION) { //Si, si
        datosGlobales.n++; //Aumentamos N para sacar la siguiente palabra...
        if(datosGlobales.n==datosGlobales.palabras.length){ //Si llegamos al limite de palabras
        JOptionPane.showMessageDialog(null, "Enhorabuena, terminaste todas las palabras!"); //Ganamos!!!!!
        datosGlobales.mezclar(); //Mezclamos las palabras otra vez.
        Ahorcado.mostrar(new Detalles()); //Nos vamos a detalles
        }
        else {
         Ahorcado.mostrar(new partida()); //Sino, reiniciamos la partida nada mas(aumentando n)
        }
       

    } else if (respuesta == JOptionPane.NO_OPTION) { //Si, no
            datosGlobales.mezclar(); //Mezclamos las palabras.
            datosGlobales.n = 0; //Reiniciamos desde donde agarramos la palabra
            Ahorcado.mostrar(new Detalles()); //Volvemos a detalles
    } else if (respuesta == JOptionPane.CLOSED_OPTION) { //Sino
            Ahorcado.mostrar(new FondoPanel()); //Pues regresamos al menu principal
    }
    
    
    }
}