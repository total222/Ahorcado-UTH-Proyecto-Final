import javax.swing.*;
public class Ahorcado
{
    public static menuPrincipal menu = new menuPrincipal(); //Creamos una instancia 
    
        public static void main(String[] args) { //Ps el metodo MAIN
        
        
            mostrar(new FondoPanel()); //Usamos el metodo para agregar un panel
            menu.setVisible(true); //Decimos que es visible(true)

    }
    
        public static void mostrar(JPanel escena) { //Para cambiar de escena
        menu.setContentPane(escena); //El parametro se usa como nuevo Panel en el menu
        menu.revalidate(); //Informamos que se va a recalcular la interfaz
        menu.repaint(); //Repintamos
    }
}