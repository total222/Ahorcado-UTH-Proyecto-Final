import java.awt.Color;
import java.awt.Font;

//Al definir estilos predeterminados, evitamos la repetición de cierto código aunque es inevitable...
public class Estilos {

    // ==========================
    // TIPOGRAFÍAS
    // ==========================

    public static final Font TITULO =
            new Font("Arial", Font.BOLD, 40);

    public static final Font TEXTO =
            new Font("Arial", Font.PLAIN, 22);

    public static final Font BOTON =
            new Font("Arial", Font.BOLD, 30);

    // ==========================
    // COLORES DE FONDO(RGB)
    // ==========================

    public static final Color FONDO_OSCURO =
            new Color(35, 35, 35);

    public static final Color FONDO_CLARO =
            new Color(240, 240, 240);


    public static final Color FONDO_GRIS =
            new Color(120, 120, 120);

    public static final Color FONDO_TRANSPARENTE = new Color(0, 0, 0, 100);


    // ==========================
    // COLORES DE TEXTO
    // ==========================

    public static final Color TEXTO_BLANCO = Color.WHITE;
    public static final Color TEXTO_NEGRO = Color.BLACK;
    public static final Color TEXTO_GRIS = Color.GRAY;



    // ==========================
    // COLORES DE BOTONES
    // ==========================

    public static final Color BOTON_PRIMARIO =
            new Color(41, 128, 185);

    public static final Color BOTON_SECUNDARIO =
            new Color(39, 174, 96);

    public static final Color BOTON_PELIGRO =
            new Color(192, 57, 43);
}