package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;
import org.example.*;

public class Atividade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        view viewer = new view();
        funcoes executar = new funcoes();


        while(true) {

            int opcaoMenu = viewer.menu();
            executar.opcoesMenu(opcaoMenu);



        }

    }
}