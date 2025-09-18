import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    // exercicio 1 - Crie um programa no qual o usuário deve inserir sua idade e o programa
        //retornará a quantidade de dias que a pessoa viveu. Pode desconsiderar os
        //anos bissextos.


        Scanner grava = new Scanner(System.in);
        int idade, dias;
        System.out.println("Insira sua idade e eu mostrarei quantos dias você viveu");
        idade = grava.nextInt();
        dias = idade * 365;
        System.out.println("Você viveu por " + dias);




        }
    }
