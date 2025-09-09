package aula.pkg5;

import java.util.Scanner;
import java.util.Random;

public class Ex5_ParOuImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        while (true) {
            System.out.print("Digite 'par' ou 'impar' (ou 'sair' para encerrar): ");
            String escolha = sc.nextLine().toLowerCase();

            if (escolha.equals("sair")) {
                System.out.println("Jogo encerrado.");
                break;
            }

            if (!escolha.equals("par") && !escolha.equals("impar")) {
                System.out.println("Escolha inválida. Tente novamente.");
                continue;
            }

            System.out.print("Digite um número de 0 a 5: ");
            int numeroUsuario = sc.nextInt();
            sc.nextLine(); // limpar buffer

            if (numeroUsuario < 0 || numeroUsuario > 5) {
                System.out.println("Número inválido. Escolha de 0 a 5.");
                continue;
            }

            int numeroPC = rand.nextInt(6);
            int soma = numeroUsuario + numeroPC;

            System.out.println("Você jogou: " + numeroUsuario);
            System.out.println("Computador jogou: " + numeroPC);
            System.out.println("Soma = " + soma);

            if (soma % 2 == 0 && escolha.equals("par") || soma % 2 != 0 && escolha.equals("impar")) {
                System.out.println("Você venceu!");
            } else {
                System.out.println("Computador venceu!");
            }
            System.out.println("-------------------");
        }
    }
}
