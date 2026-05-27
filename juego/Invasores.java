/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author FE
 */
public class Invasores extends ElementoGrafico{
    
    protected int puntos;
    protected int eVida;
    
    public Invasores(){
    
        puntos = 0;
        eVida = 0;
    }
    
    public void disparar(){
    
    }
    
    public boolean siHayColision(){
    return true;
    }
    public boolean recibirDanio(){
    return true;
    }
    
    /**
     * @return the puntos
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * @param puntos the puntos to set
     */
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    /**
     * @return the eVida
     */
    public int geteVida() {
        return eVida;
    }

    /**
     * @param eVida the eVida to set
     */
    public void seteVida(int eVida) {
        this.eVida = eVida;
    }

}
