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
public class BalaHeroe extends Bala {

    int danio;
    boolean esJugador;

    public BalaHeroe(int x, int y) {
        setSprite(".\\resources\\taladro.png");
        danio = 2;
        esJugador = true;
        vidas = 4;
        this.x = x;
        this.y = y;
    }
    @Override
    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);
    }
    @Override
    public void Aparecer(Lienzo canvas) {
        imgSprite = new Imagen(sprite);
    }
    @Override
    public void mover(Entrada e) {

        y = y + movArr;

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
