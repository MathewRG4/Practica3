/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Juego2;

/**
 *
 * @author mathew
 */
import java.util.Scanner;

public class JuegoAdivinaNumero extends Juego {
    protected int numeroAAdivinar;

    public JuegoAdivinaNumero(int numeroDeVidas) {
        super(numeroDeVidas);
    }

    // Método nuevo: valida si el número está en [0,10]
    public boolean validaNumero(int num) {
        return num >= 0 && num <= 10;
    }

    public void juega() {
        reiniciaPartida();
        numeroAAdivinar = (int) (Math.random() * 11); // número 0-10
        Scanner sc = new Scanner(System.in);
        int intento;
        int puntaje = 0;

        System.out.println("Adivina un número entre 0 y 10.");

        while (true) {
            System.out.print("Ingresa tu número: ");
            intento = sc.nextInt();

            // validar número con el método validaNumero
            if (!validaNumero(intento)) {
                System.out.println("❌ Número inválido. Debe estar entre 0 y 10.");
                continue; // vuelve a pedir número
            }

            if (intento == numeroAAdivinar) {
                System.out.println("✅ Acertaste!!");
                puntaje = numeroDeVidas * 10;
                actualizaRecord(puntaje);
                break;
            } else {
                boolean quedanVidas = quitaVida();
                if (quedanVidas) {
                    if (intento < numeroAAdivinar) {
                        System.out.println("El número a adivinar es MAYOR.");
                    } else {
                        System.out.println("El número a adivinar es MENOR.");
                    }
                } else {
                    System.out.println("❌ Game Over. El número era: " + numeroAAdivinar);
                    break;
                }
            }
        }
    }
}
