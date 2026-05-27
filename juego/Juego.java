/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juego;

import edu.epromero.util.Lienzo;

/**
 *
 * @author FE
 */
public class Juego {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        admJuego guerrilla = new admJuego();
        
        while(2>1)
        {
        guerrilla.mover();
        guerrilla.pinta();
        try {
                Thread.sleep(30);
            } catch (InterruptedException ex) {
                System.getLogger(Juego.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        
        }
    }
    
}
