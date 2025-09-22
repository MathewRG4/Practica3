/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Juego2;

/**
 *
 * @author mathew
 */
public class Aplicacion {
    public static void main(String[] args) {
        // Crear instancias con 3 vidas cada uno
        JuegoAdivinaNumero juego1 = new JuegoAdivinaNumero(3);
        JuegoAdivinaPar juego2 = new JuegoAdivinaPar(3);
        JuegoAdivinaImpar juego3 = new JuegoAdivinaImpar(3);

        System.out.println("\n--- Juego Adivina Número ---");
        juego1.juega();

        System.out.println("\n--- Juego Adivina Número PAR ---");
        juego2.juega();

        System.out.println("\n--- Juego Adivina Número IMPAR ---");
        juego3.juega();
    }
}
