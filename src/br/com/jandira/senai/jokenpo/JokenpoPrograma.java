package br.com.jandira.senai.jokenpo;

import java.util.Random;
import java.util.Scanner;

public class JokenpoPrograma {
    Scanner leitor = new Scanner(System.in);

    Random random = new Random();
    int escolhaJogador;
    int escolhaComputador;
    String pedraPapelTesoura;
    String pedraPapelTesouraComputador;
    String resultadoFinal;
    String reiniciar;

    public void escolhaDoJogador() {

        System.out.println("Escolha uma opção:");
        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("-----------------------");
        System.out.print("Digite a sua escolha: ");
        escolhaJogador = leitor.nextInt();

        suaEscolha();
    }

    public void suaEscolha() {
        if (escolhaJogador == 1) {
            pedraPapelTesoura = "PEDRA";
        } else if (escolhaJogador == 2) {
            pedraPapelTesoura = "PAPEL";
        } else if (escolhaJogador == 3) {
            pedraPapelTesoura = "TESOURA";
        }

        System.out.println("Você escolheu: " + pedraPapelTesoura);
        decidirAEscolhaDoComputador();
    }

    public void decidirAEscolhaDoComputador() {
        escolhaComputador = random.nextInt(3) + 1;

        if (escolhaComputador == 1) {
            pedraPapelTesouraComputador = "PEDRA";
        } else if (escolhaComputador == 2) {
            pedraPapelTesouraComputador = "PAPEL";
        } else {
            pedraPapelTesouraComputador = "TESOURA";
        }

        System.out.println("O computador escolheu: " + pedraPapelTesouraComputador);
        definirQuemGanhou();
    }

    public void definirQuemGanhou() {
        if (escolhaJogador == escolhaComputador) {
            resultadoFinal = "EMPATE";
        } else if (escolhaJogador == 1 && escolhaComputador == 3) {
            resultadoFinal = "VOCÊ VENCEU!!!";
        } else if (escolhaJogador == 2 && escolhaComputador == 1) {
            resultadoFinal = "VOCÊ VENCEU!!!";
        } else if (escolhaJogador == 3 && escolhaComputador == 2) {
            resultadoFinal = "VOCÊ VENCEU!!!";
        } else {
            resultadoFinal = "VOCÊ PERDE D:";
        }

        mostrarResultados();
    }

    public void mostrarResultados() {
        System.out.println("Resultado: " + resultadoFinal);

        reiniciarPrograma();
    }

    public void reiniciarPrograma() {
        leitor.nextLine();
        System.out.print("Deseja Reiniciar? (s/n): ");
        reiniciar = leitor.nextLine();

        if (reiniciar.equalsIgnoreCase("s")) {
            escolhaDoJogador();
        } else {
            System.out.println("Programa encerrado. Obrigado por jogar!");
            System.exit(0);
        }
    }
}


