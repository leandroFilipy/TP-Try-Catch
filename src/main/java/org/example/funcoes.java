package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class funcoes {
    Scanner input = new Scanner(System.in);

    public void opcoesMenu(int opcaoMenu) {
        switch (opcaoMenu) {

            case 1:
                boolean sairRepeticao1 = true;

                while (sairRepeticao1) {

                    System.out.println("|----------------------------------------|");
                    System.out.println("|   Atividade 1: Validando um Scanner    |");
                    System.out.println("|----------------------------------------|");

                    System.out.println("| Digite um numero inteiro: ");
                    System.out.print("| - ");
                    String texto1 = input.nextLine();


                    try {
                        int numero1 = Integer.parseInt(texto1);
                        System.out.println("| Você digitou o numero: " + numero1);
                        sairRepeticao1 = false;

                    } catch (Exception e) {
                        System.err.println("| ERRO! , Algo deu errado tente de novo!!");

                    }

                }
                break;

            case 2:
                boolean sairValidacao = true;

                System.out.println("|----------------------------------------|");
                System.out.println("|   Atividade 2: Validando Soma          |");
                System.out.println("|----------------------------------------|");

                while (sairValidacao) {


                    try {
                        System.out.println("| Digite o primeiro numero:   ");
                        System.out.print("| - ");
                        int n1 = input.nextInt();

                        System.out.println("| Digite o segundo numero:   ");
                        System.out.print("| - ");
                        int n2 = input.nextInt();

                        int somaTotal = n1 + n2;
                        System.out.println("| O resultado da soma é: " + somaTotal);
                        sairValidacao = false;

                    } catch (InputMismatchException erro) {
                        System.err.println("ERRO! , Algo deu errado tente de novo!!");


                    }
                }

            case 3:

                boolean continuarr = true;

                while (continuarr == true) {


                    try {

                        System.out.println("Insira o Nome do produto: ");
                        String nome = input.nextLine();

                        System.out.println("");
                        System.out.println("Insira o Valor do produto:");
                        double valor = input.nextDouble();

                        System.out.println("O nome do produto é :" + nome + " e o preço é " + valor);

                        System.out.println("Deseja voltar? \n1 para Sim\n2 para Não ");
                        int continuar = input.nextInt();

                        if (continuar == 1) {

                            continuarr = false;
                        } else if (continuar == 2) {

                            continuarr = true;
                        }

                    } catch (InputMismatchException error) {

                        System.err.println("Você inseriu um valor do tipo errado!");


                    }
                }


                break;

            case 4:

                boolean continuarrrr = true;

                while (continuarrrr == true) {

                    try {

                        System.out.println("||-----------------------------------------------------------------||");
                        System.out.println("||                      Frutaria Do Leandro                        ||");
                        System.out.println("||-----------------------------------------------------------------||");
                        System.out.println("|| 1- Cadastrar Produto                                            ||");
                        System.out.println("|| 2- Listar Produto                                               ||");
                        System.out.println("|| 3- Remover Produto                                              ||");
                        System.out.println("||                                         0 - Sair do Sistema     ||");
                        System.out.println("||-----------------------------------------------------------------||");

                        System.out.print("|| - ");
                        int escolha = input.nextInt();


                    } catch (InputMismatchException error) {

                        System.err.println("ERRO! , Algo deu errado tente de novo!!");

                    }

                }
                break;


            case 5:

                boolean continuarrr = true;

                while (continuarrr == true) {

                    System.out.println("|----------------------------------------|");
                    System.out.println("|    Atividade 5 : Validando um Scanner   |");
                    System.out.println("|----------------------------------------|");

                    boolean sairRepeticao = true;

                    while (sairRepeticao) {

                        System.out.println("| Digite um numero: ");
                        System.out.print("| - ");
                        String texto2 = input.nextLine();


                        try {
                            int numero2 = Integer.parseInt(texto2);
                            System.out.println("| Você digitou o numero: " + numero2);
                            sairRepeticao = false;

                        } catch (Exception e) {
                            System.err.println("| ERRO! , Algo deu errado tente de novo!!");

                        }

                    }

                }
                break;

            case 0:

                System.err.println("Saindo do sistema ...");
                System.exit(0);

                break;




        }
    }
}

