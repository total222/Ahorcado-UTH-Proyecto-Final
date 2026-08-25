import javax.swing.*;
import java.awt.*;
public class PanelAhorcado extends JPanel { //Tambien que sea un panel

    private int errores = 0; //Definimos una variable que 
    //ayuda a saber que cosa poner

    @Override //Sobrecarga de metodos
    protected void paintComponent(Graphics g) { //metodo automático llamado por cada renderizado
        super.paintComponent(g); //Pintamos

        // Horca
        g.drawLine(50, 250, 150, 250); //Inicio = (50,250)
        g.drawLine(100, 250, 100, 50); //Asi con los demas hasta dibujar una horca
        g.drawLine(100, 50, 180, 50);
        g.drawLine(180, 50, 180, 80);

        
        
        
        // Cabeza
        if (errores >= 6)//La logica aqui es que cada aumento de errores,
        //este se hace mayor que los numeros de abajo, 
        //haciendo que se pinten sin quitarse, esto al acceder a los otros casos al mismo tiempo
        g.drawOval(160, 80, 40, 40); //Posicion del ovalo = (160, 80). Ancho/alto = (40, 40).

        // Cuerpo
        if (errores >= 5)
            g.drawLine(180, 120, 180, 180); //Lo mismo que en la horca, y asi para los demas..

        // Brazo izquierdo
        if (errores >= 4)
            g.drawLine(180, 140, 160, 160);

        // Brazo derecho
        if (errores >= 3)
            g.drawLine(180, 140, 200, 160);

        // Pierna izquierda
        if (errores >= 2)
            g.drawLine(180, 180, 160, 210);

        // Pierna derecha
        if (errores >= 1)
            g.drawLine(180, 180, 200, 210);
    }

    public void Errores(int errores) { //Simplemente asignamos a errores
        this.errores = errores;
        repaint(); //Repintamos toda la escena.
    }
}