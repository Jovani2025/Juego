/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.Lienzo;

/**
 *
 * @author FE
 */
public class Bala extends ElementoGrafico{
    protected int danio;
    protected int vidas;
    protected boolean esJugador;
    protected boolean dIzquierdo;
    public Bala(){
    
    }
    @Override
    public void pinta(Lienzo canvas){
    
    }
    @Override
    public void Aparecer(Lienzo canvas){
    
    }
    @Override
    public void mover(Entrada e){
    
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
