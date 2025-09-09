package aula.pkg5;

import java.util.Scanner;

public class Ex1_MediaIdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade, soma = 0, contador = 0;

        System.out.println("Digite as idades dos alunos (valor negativo para encerrar): ");
        idade = sc.nextInt();

        while (idade >= 0) {
            soma += idade;
            contador++;
            idade = sc.nextInt();
        }

        if (contador > 0) {
            double media = (double) soma / contador;
            System.out.println("Média da turma: " + media);
        } else {
            System.out.println("Nenhuma idade válida informada.");
        }
    }
}
