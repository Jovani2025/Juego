/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.ComportamientoEnemigo;
import edu.epromero.util.Cronometro;
import edu.epromero.util.Destruible;
import edu.epromero.util.Imagen;
import edu.epromero.util.Lienzo;
import java.util.Random;

/**
 *
 * @author FE
 */
@ComportamientoEnemigo
public class Destructor extends NaveEnemiga {

    protected boolean dIzquierdo;

    public Destructor(int x, int y) {
        setSprite(".\\resources\\Destructor.png");
        vidas = 5;
        puntos = 50;
        this.tocaDisparar = new Cronometro();
        dIzquierdo = true;
        this.x = x;
        this.y = y;

        Random aleatorio = new Random();
        this.movHor = 3 + aleatorio.nextInt(10);

    }

    @Override
    public void pinta(Lienzo canvas) {
        canvas.dibujo(x, y, imgSprite);

    }

    public void Aparecer(Lienzo canvas) {
        imgSprite = new Imagen(sprite);
    }

    public void mover(Entrada e) {
        x = x + movHor;

        if (x >= 1160) {
            x = 1160;
            movHor = -movHor;
        }

        if (x <= 0) {
            x = 0;
            movHor = -movHor;
        }

    }

    public boolean tocaDisparar() {

        if (this.tocaDisparar.elapsedTime() >= 3.0) {
            this.tocaDisparar = new Cronometro();
            return true;
        }
        return false;
    }

    public BalaDestructor generarDisparoIntercalado() {
        int puntoDisparoX;

        if (dIzquierdo) {
            // Lado izquierdo de la imagen
            puntoDisparoX = (int) this.x;
            System.out.println("Enemigo dispara desde el ala IZQUIERDA.");
        } else {
            // Lado derecho (posición base + el ancho del sprite)
            puntoDisparoX = (int) this.x + (int) this.anchoX;
            System.out.println("Enemigo dispara desde el ala DERECHA.");
        }

        // Alternamos el estado para el próximo ciclo de 3 segundos
        dIzquierdo = !dIzquierdo;

        // Retornamos el proyectil (ajusta el eje Y según donde empiece a bajar)
        return new BalaDestructor(puntoDisparoX, (int) this.y);
    }

    public int getPuntos(int puntos) {
        return puntos;
    }

}
