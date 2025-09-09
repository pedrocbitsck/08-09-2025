package aula.pkg5;

import java.util.Scanner;

public class Ex2_ValidacaoSenha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senha = "";

        while (!senha.equals("1234")) {
            System.out.print("Digite a senha: ");
            senha = sc.nextLine();
            if (!senha.equals("1234")) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        }
        System.out.println("Senha correta! Acesso permitido.");
    }
}
