/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.main;

class Onibus {

    private final int capacidadeMaxima;
    private int assentosDisponiveis;

    public Onibus(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
        this.assentosDisponiveis = capacidadeMaxima;
    }

    public void reservarAssento(String agente) {
        synchronized (this) {
            while (assentosDisponiveis == 0) {
                try {
                    System.out.println(agente + " aguardando cancelamento...");
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            assentosDisponiveis--;
            System.out.println(
                agente + " realizou a venda. Assentos restantes: " + assentosDisponiveis
            );
        }
    }

    public void cancelarPassagem() {
        synchronized (this) {
            if (assentosDisponiveis < capacidadeMaxima) {
                assentosDisponiveis++;
                System.out.println(
                    "Cancelamento realizado. Assentos disponíveis: " + assentosDisponiveis
                );
                notifyAll();
            }
        }
    }
}
