/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

import edu.epromero.util.Cronometro;

import static java.awt.event.KeyEvent.VK_SPACE;
import edu.epromero.util.Lienzo;
import java.util.ArrayList;

/**
 *
 * @author FE
 */
public class admJuego {

    int spawnX;
    int spawnY;
    boolean iniciarJuego = false;

    Lienzo canvas;
    Heroe rebelde;
    edu.epromero.util.Imagen fondoEspacial;

    ArrayList<ElementoGrafico> listaEnemigos;
    ArrayList<BalaHeroe> listaBalas;
    ArrayList<BalaDestructor> listaBalasEne;

    public admJuego() {
        int i;
        canvas = new Lienzo();
        rebelde = new Heroe();
        fondoEspacial = new edu.epromero.util.Imagen(".\\resources\\espacio.jpg");
        //Estructura de Arrays con capacidad de remove
        listaEnemigos = new ArrayList<>();
        listaBalas = new ArrayList<>();
        listaBalasEne = new ArrayList<>();

        listaEnemigos.add(new Destructor(1350, 350));
        listaEnemigos.add(new Destructor(-200, 450));
        listaEnemigos.add(new Destructor(-200, 550));
        listaEnemigos.add(new AveDePresa(100, 750));
        listaEnemigos.add(new AveDePresa(500, 750));
        listaEnemigos.add(new AveDePresa(900, 750));

        canvas.ponTamanioLienzo(1200, 600);
        canvas.ponEscalaX(0, 1200);
        canvas.ponEscalaY(0, 600);
        Aparecer();
    }

    public void Aparecer() {
        rebelde.Aparecer(canvas);
        int i;
        for (i = 0; i < listaEnemigos.size(); i++) {
            listaEnemigos.get(i).Aparecer(canvas);

        }
    }

    public void pinta() {
        int i;

        canvas.limpia();
        canvas.dibujo(600, 300, fondoEspacial);
        rebelde.pinta(canvas);
        for (i = 0; i < listaEnemigos.size(); i++) {
            listaEnemigos.get(i).pinta(canvas);

        }

        for (i = 0; i < listaBalas.size(); i++) {

            listaBalas.get(i).pinta(canvas);
        }

        for (i = 0; i < listaBalasEne.size(); i++) {
            listaBalasEne.get(i).pinta(canvas);
        }
        canvas.mostrar(20);
    }

    public void mover() {
        Entrada e;
        int i;
        e = new Entrada();
        e.setMiCanvas(canvas);
        e.setHeroe(rebelde);

        if (e.getMiCanvas().fuePulsadaTecla(VK_SPACE)) {
            iniciarJuego = true;
        }
        rebelde.mover(e);

        if (iniciarJuego) {
            for (i = 0; i < listaEnemigos.size(); i++) {
                ElementoGrafico enemigoCreado = listaEnemigos.get(i);
                enemigoCreado.mover(e);

                if (enemigoCreado.tocaDisparar()) {
                    BalaDestructor nuevaBalaE = enemigoCreado.generarDisparoIntercalado();
                    nuevaBalaE.Aparecer(canvas);

                    // La añadimos a la lista general para que se actualice y pinte
                    listaBalasEne.add(nuevaBalaE);

                }
            }
            for (i = listaBalasEne.size() - 1; i >= 0; i--) {
                Bala balaGenerica = listaBalas.get(i);

                // 2. Le haces un Cast a BalaHeroe para liberar el método getDanio()
                BalaHeroe bala = (BalaHeroe) balaGenerica;

                for (int j = listaEnemigos.size() - 1; j >= 0; j--) {
                    ElementoGrafico enemigo = listaEnemigos.get(j);

                    if (bala.hayColision(enemigo)) {
                        System.out.println("¡Impacto manual detectado!");

                        // ¡Ahora sí va a reconocer el daño sin protestar!
                        enemigo.recibirDanio(bala.getDanio());
                        listaBalas.remove(i);

                        if (enemigo.getVidasActuales() <= 0) {
                            listaEnemigos.remove(j);
                        }
                        break;
                    }
                }
            }
        }

    }
    //Teclear y disparar

if (e.getMiCanvas().fuePulsadaTecla(VK_SPACE) == true) {
            spawnX = (int) rebelde.getX();
            spawnY = (int) rebelde.getY();
            BalaHeroe nuevaBala = new BalaHeroe(spawnX, spawnY);
            nuevaBala.Aparecer(canvas);
            listaBalas.add(nuevaBala);
        }
        //Mover y limpiar balas
        for (i = listaBalas.size() - 1; i >= 0; i--) {
            listaBalas.get(i).mover(e);
            if (listaBalas.get(i).getY() < 0) {
                listaBalas.remove(i);
            }
        }
    }
}
