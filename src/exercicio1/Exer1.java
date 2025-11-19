package exercicio1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exer1 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while(true) {

            try {

                System.out.print("Digite o primeiro número inteiro: ");
                int num1 = scan.nextInt();

                System.out.print("Digite o segundo número inteiro: ");
                int num2 = scan.nextInt();

                System.out.println("\nO resultado da divisão é: " + (num1 / num2));
                break;

            } catch (InputMismatchException e ) {
                System.out.println("\nVocê digitou um número que não é inteiro, tente novamente!\n");
                scan.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("\nVocê está tentando realizar uma divisão inválida! Não é possível dividir por zero, tente novamente!\n");
            }

        }

        scan.close();

    }

}