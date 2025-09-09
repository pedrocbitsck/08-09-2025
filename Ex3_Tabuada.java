package aula.pkg5;

import java.util.Scanner;

public class Ex3_Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.print("Digite um número inteiro positivo: ");
        numero = sc.nextInt();

        if (numero > 0) {
            int i = 1;
            while (i <= 10) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
                i++;
            }
        } else {
            System.out.println("Número inválido. Deve ser positivo.");
        }
    }
}
