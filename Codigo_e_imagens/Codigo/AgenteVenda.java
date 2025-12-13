/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.main;

import java.util.concurrent.Semaphore;

class AgenteVenda extends Thread {

    private static final Semaphore SEMAFORO = new Semaphore(3);

    private final Onibus onibus;
    private final String nome;

    public AgenteVenda(Onibus onibus, String nome) {
        this.onibus = onibus;
        this.nome = nome;
    }

    @Override
    public void run() {
        try {
            SEMAFORO.acquire();
            onibus.reservarAssento(nome);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            SEMAFORO.release();
        }
    }
}
