import java.util.*;
public class datosGlobales
{
    //Aqui se manejan los datos globales que no dependen de nadie mas
    
    //======================
    //     CONSTANTES
    //=====================
    public static int jugadasGanadas = 0; 
    public static int jugadasPerdidas = 0;
    public static int puntaje = 0;
    public static int intentos = 6;
    public static int n = 0;
    public static boolean[] premioCanjeado = new boolean[4];
    public static String[] palabras = {
    "computadora",
    "programacion",
    "elefante",
    "montaña",
    "universidad",
    "astronauta",
    "bicicleta",
    "chocolate",
    "murcielago",
    "aventurero",
    "biblioteca",
    "helicoptero",
    "mariposa",
    "laboratorio",
    "electricidad",
    "continente",
    "muralla",
    "paraguas",
    "cocodrilo",
    "telescopio"
};

public static Random r  = new Random();

//Este algoritmo permite que siempre se mezclen las palabras

public static void mezclar() {
for (int i = palabras.length - 1; i > 0; i--) { //De ultimo a inicio

    int j = r.nextInt(i + 1); //Aleatorio de 0 a ultimo

    String temp = palabras[i]; //Temporal es el i en palabra
    palabras[i] = palabras[j]; //Luego ese pasa a ser el aleatorio de j
    palabras[j] = temp; //Y el aleatorio de J pasa a ser el que guardamos de i antes de ser cambiado
    //Al final, el arreglo se ha mezclado completito.
}
}

}
