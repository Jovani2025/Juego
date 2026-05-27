/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.Destruible;
import java.awt.image.BufferedImage;
import edu.epromero.util.Imagen;
import edu.epromero.util.Lienzo;

/**
 *
 * @author FE
 */
public class ElementoGrafico implements Destruible{

    protected double x;
    protected double y;
    protected double anchoX;
    protected double altoY;
    protected String sprite;
    protected Imagen imgSprite;
    protected int vidas;
    protected int limXM;

    protected int movHor = 5;
    protected static final int IZQUIERDA = -1;
    protected int movVer = -5;
    protected int movArr = 5;

    public ElementoGrafico() {
        x = 0;
        y = 0;
        sprite = "";
        imgSprite = null;
    }

    /*
    *Metodos que dibujaran las formas elementales de este juego
     */
    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);

    }

    public void Aparecer(Lienzo canvas) {
        imgSprite = new Imagen(sprite);
    }

    public void mover(Entrada e) {

    }

    public boolean tocaDisparar(){
    return false;
    }
    
    public BalaDestructor generarDisparoIntercalado(){
    return null;
    }
    
    public boolean hayColision(ElementoGrafico miCanvas){
    
        double izA = this.x;
        double deA = this.x + this.anchoX;
        double arrA = this.y + this.altoY;
        double abA = this.y;
        
        double izB = miCanvas.getX();
        double deB = miCanvas.getX() + this.anchoX;
        double arrB = miCanvas.getY() + this.altoY;
        double abB = miCanvas.getY();
        
        if (izA < deB &&
        deA > izB &&
        abA < arrB &&
        arrA > abB) {
        
        return true; // ¡Se están tocando!
    }
        
    return false;
    }
    
    public void recibirDanio(int danio) {
        this.vidas -= danio;
    }
    
    @Override
    public int getVidasActuales() {
        return this.vidas;
    }
    

    /**
     * @return the x
     */
    public double getX() {
        return x;
    }

    /**
     * @param x the x to set
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * @return the y
     */
    public double getY() {
        return y;
    }

    /**
     * @param y the y to set
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * @return the Sprite
     */
    public String getSprite() {
        return sprite;
    }

    /**
     * @param Sprite the Sprite to set
     */
    public void setSprite(String Sprite) {
        this.sprite = Sprite;
    }

    /**
     * @return the imgSprite
     */
    public Imagen getImgSprite() {
        return imgSprite;
    }

    /**
     * @param imgSprite the imgSprite to set
     */
    public void setImgSprite(Imagen imgSprite) {
        this.imgSprite = imgSprite;
    }

    /**
     * @return the anchoX
     */
    public double getAnchoX() {
        return anchoX;
    }

    /**
     * @param anchoX the anchoX to set
     */
    public void setAnchoX(double anchoX) {
        this.anchoX = anchoX;
    }

    /**
     * @return the altoY
     */
    public double getAltoY() {
        return altoY;
    }

    /**
     * @param altoY the altoY to set
     */
    public void setAltoY(double altoY) {
        this.altoY = altoY;
    }

    @Override
    public boolean recibirDanio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
