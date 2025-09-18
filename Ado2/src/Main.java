import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //exercicio 2 - O usuário informará uma quantidade de dias e o programa deve retornar a
        // quantidade de segundos correspondente.


        Scanner grava = new Scanner(System.in);
        int dias,segundos;

        System.out.println("Insira os dias");
        dias = grava.nextInt();

        segundos = dias * 86400;

        System.out.println(dias + " tem um total de " + segundos + " segundos");

    }
}