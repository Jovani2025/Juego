/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.Destruible;
import static java.awt.event.KeyEvent.VK_RIGHT;
import static java.awt.event.KeyEvent.VK_LEFT;
import edu.epromero.util.Imagen;
import edu.epromero.util.Lienzo;
import java.awt.image.BufferedImage;

/**
 *
 * @author FE
 */
public class Heroe extends ElementoGrafico {
    BufferedImage dimension;
    Destruible hola;
    
    //Se establece la ruta hacia el Sprite de la nave del heroe
    public Heroe() {
        setSprite(".\\resources\\Heroe.png");
        imgSprite = new Imagen(getSprite());
        dimension = imgSprite.getImage();
        anchoX = dimension.getWidth();
        altoY = dimension.getHeight();
        this.vidas = 4;
        
    }
    /*Se pide la memoria y se solicita la ruta de la imagen
    *Además se establece la posición de inicio
    */
    @Override
    public void Aparecer(Lienzo canvas) {    
        this.x = (canvas.pideLimiteXMax()- anchoX) / 2;
        this.y =  canvas.pideLimiteYMin() + (altoY + 20);

    }
    //Pinta la nave y su posición
    @Override
    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);
    }
    @Override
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
    @Override
    public void recibirDanio(int danio){
    this.vidas -= danio;
    }
    @Override
    public int getVidasActuales() {
        return this.vidas;
    }
    
}
