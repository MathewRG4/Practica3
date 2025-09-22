/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Juego2;

/**
 *
 * @author mathew
 */
public class Juego {
    protected int numeroDeVidas;
    protected int record;

    public Juego(int numeroDeVidas) {
        this.numeroDeVidas = numeroDeVidas;
        this.record = 0;
    }

    public void reiniciaPartida() {
        this.numeroDeVidas = 3; // Reinicia con 3 vidas
        System.out.println("La partida se ha reiniciado. Vidas = " + numeroDeVidas);
    }

    public void actualizaRecord(int puntos) {
        if (puntos > record) {
            record = puntos;
            System.out.println("🎉 Nuevo récord: " + record);
        }
    }

    public boolean quitaVida() {
        if (numeroDeVidas > 0) {
            numeroDeVidas--;
            System.out.println("Perdiste una vida. Vidas restantes: " + numeroDeVidas);
        }
        return numeroDeVidas > 0;
    }

    public int getNumeroDeVidas() {
        return numeroDeVidas;
    }

    public int getRecord() {
        return record;
    }
}
