
import javax.swing.*;
import java.awt.*;

class FondoPanel extends JPanel {

    private Image imagenFondo;
    private JLabel lblTitulo; //Un titulo cualquiera

    //Boton 1, 2, 3... y el de salir
    private JButton btn1; 
    private JButton btn2;
    private JButton btn3;
    private JButton btn4;
    private JButton btnSalir;
    
    
    public FondoPanel() {
          
        setLayout(new BorderLayout());
        
        JPanel panelSuperior = new JPanel(); //Crea un JPanel
        panelSuperior.setOpaque(false); //Evita que el Panel dibuje su propio fondo, asi que la imagen de fondo se ve por detras.
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS)); //Usa una configuración de manejo de componentes de tipo BoxLayout en eje Y
        //Esto quiere decir que los elementos se van a ver verticalmente. si fuera X_AXIS, se verian horizontales.

        lblTitulo = new JLabel("AHORCADO"); //Pues un titulo
        lblTitulo.setFont(Estilos.TITULO); //Configurando tipografia...
        lblTitulo.setBackground(Estilos.FONDO_TRANSPARENTE);
        lblTitulo.setForeground(Estilos.TEXTO_NEGRO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT); //Define que el texto debe estar centrado en X.

        panelSuperior.add(lblTitulo); //Recien añadimos el titulo

        add(panelSuperior, BorderLayout.NORTH); //El panel padre añade al de los componentes en la region norte
        //Esto es la parte superior de la ventana...

        //--------------------------
        // BOTONES
        //--------------------------

        JPanel panelCentro = new JPanel(); //Creamos el panel para la region centrica
        panelCentro.setOpaque(false); //Impedimos que se pinte su fondo
        panelCentro.setPreferredSize(new Dimension(1200, 50)); //Creamos la dimension que queremos del centro
        panelCentro.setLayout(new GridLayout(1, 5, 10, 10)); //Creamos un grid de 4 filas y 1 columna con 20 pixeles de distancia en eje XY
        
        btn1 = new JButton("Jugar"); //Creamos 4 botoncitos...
        btn2 = new JButton("Detalles");
        btn3 = new JButton("Como jugar");
        btn4 = new JButton("Premios");
        btnSalir = new JButton("Salir");
        
        //Esta parte aburrida y grande es para configurar los estilos de los botones XD...
        btn1.setFont(Estilos.BOTON); //TIpografia
        btn1.setBackground(Estilos.BOTON_SECUNDARIO); //Color de fondo
        btn1.setForeground(Estilos.TEXTO_BLANCO); //Color de tipografia

        btn2.setFont(Estilos.BOTON);
        btn2.setBackground(Estilos.FONDO_OSCURO);
        btn2.setForeground(Estilos.TEXTO_BLANCO);
        
        btn3.setFont(Estilos.BOTON);
        btn3.setBackground(Estilos.FONDO_OSCURO);
        btn3.setForeground(Estilos.TEXTO_BLANCO);
        
        btn4.setFont(Estilos.BOTON);
        btn4.setBackground(Estilos.FONDO_OSCURO);
        btn4.setForeground(Estilos.TEXTO_BLANCO);
    
        btnSalir.setFont(Estilos.BOTON);
        btnSalir.setBackground(Estilos.BOTON_PELIGRO);
        btnSalir.setForeground(Estilos.TEXTO_BLANCO);
        
        panelCentro.add(btn1); //Añadimos al panel centrico...
        panelCentro.add(btn2);
        panelCentro.add(btn3);
        panelCentro.add(btn4);
        panelCentro.add(btnSalir);

        JPanel contenedor = new JPanel(new GridBagLayout()); //Permite hacer grillas con tamaños personalizados
        contenedor.setOpaque(false); //Hacemos que no pinte su propio fondo
        contenedor.add(panelCentro); //le añadimos la grilla centrica
        //Esto es asi porque por defecto, la grilla panelCentro tomara como dimension 900x600, haciendo botones gigantescos
        //Por defecto, el verdadero tamaño del panel es mas pequeño y es el que calcula el contenedor. Por eso modificamos la dimension anteriormente.

        add(contenedor, BorderLayout.SOUTH); //Hacemos que lo añada al centro... nuestro panel principal...

        //Aqui simplemente usamos la version lambda de la llamada de eventos de los botones...
        btn1.addActionListener(e -> {
        Ahorcado.mostrar(new partida());
        });

        btn2.addActionListener(e -> {
        Ahorcado.mostrar(new Detalles());
        });

        btn3.addActionListener(e -> {
        Ahorcado.mostrar(new comoJugar());
        });
        
        btn4.addActionListener(e -> {
        Ahorcado.mostrar(new tiendaPuntos());
        });

        btnSalir.addActionListener(e -> {
         System.exit(0);
        });
        
        
          ImageIcon icono = new ImageIcon("C:/Users/jared/Downloads/ahorcadosProyectoJared/ahorcado.jpg"); //Creamos una imagen incon
          imagenFondo = icono.getImage(); //Obtenemos la imagen del icono
            //Esto pues ocurre si nu usamos el metodo para settear la imagen de fondo xd
            //Por cierto, si no funciona el juego, cambie la ruta de la imagen a donde lo tiene instalado!!
    }  
          
          
    

    public void setImagenFondo(Image imagen) { 
        // Esto SOLO si usaramos este metodo en algun momento
        this.imagenFondo = imagen; //Decimos que nuestra variable privada es igual al parametro.
        repaint(); //RE pintamos la imagen xd
    }

    @Override //Defimos que vamos a sobrecargar el metodo de paintComponent de del panel perosnalizado
    protected void paintComponent(Graphics g) { //Este metodo simplemente es que el que usa java para pintar los paneles en la pantalla
        super.paintComponent(g); //Esto pues para decirle que empiece a pintar el componente

        if (imagenFondo != null) {
            g.drawImage( //Y pue la pintamos xd
                    imagenFondo, //Image
                    0, //X ppsicion
                    0, //Y posicon
                    getWidth(), //Obtiene el tamaño del panel en ancbo
                    getHeight(), //Obtiene el tamaño del panel en ancho
                    this //Pinta en el panel actual.
            );
        } else { //Si no hay imagen, pues simplemente hacemos un color gris de fondo...
            // Color por defecto si no hay imagen
            g.setColor(new Color(45, 45, 45)); //Crea un nuevo color
            g.fillRect(0, 0, getWidth(), getHeight()); //Crea un nuevo rellenado con posx, posy y 900 x 600
            //Estos metodos no se llaman porque ya lo hacen automaticamente al crear el componentew, aqui solo estamos personalizando ese metodo
            //Para que haga lo que nosotros queremos que haga xd...
        }
    }
}