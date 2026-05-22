package com.gustavolucasdev.application;

import com.gustavolucasdev.entities.Estudantes;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos quartos serão alugados? ");
        int qntdAlugueis = sc.nextInt();

        //Vetor dos quartos da pensão
        Estudantes[] quartos = new Estudantes[10];

        for (int i = 0; i < qntdAlugueis; i++) {

            sc.nextLine();
            System.out.println();
            System.out.println("Aluguel #" + (i + 1));
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Quarto: ");
            int quartoEscolhido = sc.nextInt();
            //Criando estudante
            Estudantes estudante = new Estudantes(nome, email, quartoEscolhido);

            //Guardando estudante no quarto escolhido
            quartos[quartoEscolhido] = estudante;
        }

        //Mostrando quartos já ocupados
        System.out.println("Quartos ocupados:");
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] != null) {
                System.out.println(i + ": " + quartos[i].getNome() + ", " + quartos[i].getEmail());
            }
        }
        //Mostrando quartos sem ocupaçao
        System.out.println("Quartos disponíveis: ");
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] == null){
                System.out.print(i + " | ");
            }
        }

        sc.close();
    }
}