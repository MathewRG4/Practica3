/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Juego;

/**
 *
 * @author mathew
 */
public class Juego {
    // Atributos
    protected int numeroDeVidas;
    protected int record;

    // Constructor
    public Juego(int numeroDeVidas) {
        this.numeroDeVidas = numeroDeVidas;
        this.record = 0; // Inicializamos record en 0
    }

    // Reinicia la partida
    public void reiniciaPartida() {
        this.numeroDeVidas = 5; // Reinicia siempre con 5 vidas (puedes ajustar)
        System.out.println("La partida se ha reiniciado. Vidas = " + numeroDeVidas);
    }

    // Actualiza récord si el puntaje es mayor
    public void actualizaRecord(int puntos) {
        if (puntos > record) {
            record = puntos;
            System.out.println("🎉 Nuevo récord: " + record);
        }
    }

    // Quita una vida y devuelve true si aún quedan, false si ya no
    public boolean quitaVida() {
        if (numeroDeVidas > 0) {
            numeroDeVidas--;
            System.out.println("Perdiste una vida. Vidas restantes: " + numeroDeVidas);
        }
        return numeroDeVidas > 0;
    }

    // Getters
    public int getNumeroDeVidas() {
        return numeroDeVidas;
    }

    public int getRecord() {
        return record;
    }
}
