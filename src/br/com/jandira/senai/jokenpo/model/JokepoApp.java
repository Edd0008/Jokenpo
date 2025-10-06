package br.com.jandira.senai.jokenpo.model;

import br.com.jandira.senai.jokenpo.JokenpoPrograma;

public class JokepoApp {

    public static void main (String[]args){
        System.out.println("Inciando aplicativo.........");
        System.out.println("----------------------------------");
        System.out.println("             JoKenPo              ");
        System.out.println("----------------------------------");

        br.com.jandira.senai.jokenpo.JokenpoPrograma jokenpo = new JokenpoPrograma();
        jokenpo.escolhaDoJogador();
    }
}
