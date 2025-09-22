/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Juego;

/**
 *
 * @author mathew
 */
import java.util.Scanner;

public class JuegoAdivinaNumero extends Juego {
    // Atributo extra
    private int numeroAAdivinar;

    // Constructor que pasa numeroDeVidas al padre
    public JuegoAdivinaNumero(int numeroDeVidas) {
        super(numeroDeVidas);
    }

    // Método juega
    public void juega() {
        reiniciaPartida(); // 1) Reinicia la partida
        numeroAAdivinar = (int) (Math.random() * 11); // 2) Genera número 0-10
        Scanner sc = new Scanner(System.in);
        int intento;
        int puntaje = 0;

        System.out.println("Adivina un número entre 0 y 10.");

        while (true) {
            System.out.print("Ingresa tu número: ");
            intento = sc.nextInt();

            if (intento == numeroAAdivinar) { // 4a) Adivinó
                System.out.println("✅ Acertaste!!");
                puntaje = numeroDeVidas * 10; // puntaje depende de vidas
                actualizaRecord(puntaje);
                break;
            } else {
                // 4b) Diferente → quitar vida
                boolean quedanVidas = quitaVida();
                if (quedanVidas) { // 4c) Aún quedan vidas
                    if (intento < numeroAAdivinar) {
                        System.out.println("El número a adivinar es MAYOR. Intenta de nuevo.");
                    } else {
                        System.out.println("El número a adivinar es MENOR. Intenta de nuevo.");
                    }
                } else { // 4d) Ya no hay vidas
                    System.out.println("❌ Game Over. El número era: " + numeroAAdivinar);
                    break;
                }
            }
        }
    }
}
