package aula.pkg5;

import java.util.Scanner;

public class Ex4_Fatorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.print("Digite um número inteiro não negativo: ");
        numero = sc.nextInt();

        if (numero >= 0) {
            int fatorial = 1;
            int i = 1;
            while (i <= numero) {
                fatorial *= i;
                i++;
            }
            System.out.println("Fatorial de " + numero + " = " + fatorial);
        } else {
            System.out.println("Número inválido. Deve ser não negativo.");
        }
    }
}
