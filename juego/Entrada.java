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
public class Entrada {

    protected Lienzo miCanvas;
    protected Heroe heroe;
    protected int tecla;
    /**
     * @return the miCanvas
     */
    public Lienzo getMiCanvas() {
        return miCanvas;
    }

    /**
     * @param miCanvas the miCanvas to set
     */
    public void setMiCanvas(Lienzo miCanvas) {
        this.miCanvas = miCanvas;
    }

    /**
     * @return the heroe
     */
    public Heroe getHeroe() {
        return heroe;
    }

    /**
     * @param heroe the heroe to set
     */
    public void setHeroe(Heroe heroe) {
        this.heroe = heroe;
    }

    /**
     * @return the tecla
     */
    public int getTecla() {
        return tecla;
    }

    /**
     * @param tecla the tecla to set
     */
    public void setTecla(int tecla) {
        this.tecla = tecla;
    }
    
}
