/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;
import static java.awt.event.KeyEvent.VK_RIGHT;
import static java.awt.event.KeyEvent.VK_LEFT;
import edu.epromero.util.Imagen;
import edu.epromero.util.Lienzo;

/**
 *
 * @author FE
 */
public class Achkael_ll extends ElementoGrafico {

    //Se establece la ruta hacia el Sprite de la nave del heroe
    public Achkael_ll() {
        setSprite(".\\resources\\Heroe.jpg");
        
    }
    /*Se pide la memoria y se solicita la ruta de la imagen
    *Además se establece la posición de inicio
    */
    @Override
    public void Aparecer(Lienzo canvas) {
        imgSprite = new Imagen(getSprite());
        x = (canvas.pideLimiteXMax()- 78) / 2;
        y = 78;

    }
    //Pinta la nave y su posición
    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);
    }
    
    public void mover(Entrada e)
    {
        System.out.println("El bucle está leyendo los controles. Tecla actual en canvas: " + e.getMiCanvas().fuePulsadaTecla(VK_RIGHT));
        if(e.getMiCanvas().fuePulsadaTecla(VK_RIGHT) == true){
        x = x + 20;
        }
        System.out.println("El bucle está leyendo los controles. Tecla actual en canvas: " + e.getMiCanvas().fuePulsadaTecla(VK_LEFT));
        if(e.getMiCanvas().fuePulsadaTecla(VK_LEFT) == true){
        x = x - 20;
    }
    }
}
