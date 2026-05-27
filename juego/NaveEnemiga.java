/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;
import edu.epromero.util.Cronometro;
import edu.epromero.util.Destruible;

/**
 *
 * @author FE
 */
public abstract class NaveEnemiga extends ElementoGrafico{
    
    protected String nombre;
    protected int puntos;
    protected int vidas;
    
    protected Cronometro tocaDisparar;
    
    public NaveEnemiga(){
        
        nombre = "";
        puntos = 0;
        vidas = 0;
    }
    
    public boolean tocaDisparar(){
    return true;
    }
    public int getPuntos(int puntos){
    return this.puntos;
    }
    @Override
    public int getVidasActuales() {
        return this.vidas;
    }
    public void recibirDanio(int danio){
    this.vidas -= danio;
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
        return vidas;
    }

    /**
     * @param eVida the eVida to set
     */
    public void seteVida(int eVida) {
        this.vidas = eVida;
    }

}
