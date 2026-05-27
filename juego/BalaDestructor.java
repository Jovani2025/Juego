/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.Imagen;
import edu.epromero.util.Lienzo;

/**
 *
 * @author FE
 */
public class BalaDestructor extends Bala {

    protected int danio;
    protected boolean esJugador;

    public BalaDestructor(int x, int y) {

        setSprite(".\\resources\\bala.png");
        danio = 1;
        esJugador = false;
        this.x = x;
        this.y = y;
    }

    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);
    }

    public void Aparecer(Lienzo canvas) {
        imgSprite = new Imagen(sprite);
    }

    public void mover(Entrada e) {
        y = y - movArr;
    }
}
