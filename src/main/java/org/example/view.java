package org.example;

import java.util.Scanner;

public class view {
    Scanner input = new Scanner(System.in);
    public int  menu(){

        System.out.println("|----------------------------------------|");
        System.out.println("|               TRY CATCH                |");
        System.out.println("|----------------------------------------|");
        System.out.println("| 1 - Atividade 1                        |");
        System.out.println("| 2 - Atividade 2                        |");
        System.out.println("| 3 - Atividade 3                        |");
        System.out.println("| 4 - Atividade 4                        |");
        System.out.println("| 5 - Atividade 05                       |");
        System.out.println("|                                        |");
        System.out.println("|                              0 - sair  |");
        System.out.println("|----------------------------------------|");
        System.out.print("| - ");
        int opcao = input.nextInt();

        return opcao;
    }
}
