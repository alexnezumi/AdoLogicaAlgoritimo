import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //exercico 3 - José trabalha com atendimento ao cliente e seu salário é calculado com
        //uma parte fixa de 2300 reais adicionada de uma parte variável de 50 reais
        //por cada cliente atendido no período. José está se sentindo perdido sem
        //saber o quanto vai receber no final do mês e pediu para você fazer um
        //programa em que ele entra com a quantidade de pessoas que foram
        //atendidas no mês e o programa retorna o salário bruto, o desconto de 15%
        //de IR, o desconto de 7% de INSS e o salário líquido esperado.

        Scanner grava = new Scanner(System.in);

        double salario = 2300, contaC,contaIr,contaInss, totalBruto;
        int cliente;
        DecimalFormat DF = new DecimalFormat("#0.00");

        System.out.println("Quantos clientes você atendeu no mês?");
        cliente = grava.nextInt();

        contaC = ((cliente * 50) + salario);
        System.out.println("Sem os descontos seu salário deveria ser de: " + (DF.format(contaC)));
        contaIr = contaC * 0.15;
        System.out.println("Primeiro desconto aplicado, o do Imposto de Renda: -" + (DF.format(contaIr)));
        contaInss = contaC * 0.07;
        System.out.println("Segundo desconto aplicado, o INSS: -" +(DF.format(contaInss)));
        totalBruto = (contaC - contaIr) - contaInss;

        System.out.println("O seu salário bruto vai ser de: " + (DF.format(totalBruto)));
    }
}