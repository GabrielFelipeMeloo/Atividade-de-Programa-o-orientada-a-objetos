/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.main;

public class Main {

    public static void main(String[] args) {

        Onibus onibus = new Onibus(5);

        for (int i = 1; i <= 7; i++) {
            new AgenteVenda(onibus, "Agente " + i).start();
        }

        new Cancelamento(onibus).start();
    }
}


