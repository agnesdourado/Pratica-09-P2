package exercicio2;

import java.util.Scanner;

public class Teste {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        SistemaLogin sistemaLogin = new SistemaLogin();

        try {
            System.out.print("Digite o login: ");
            String login = scan.next();

            System.out.print("Agora digite a senha: ");
            String senha = scan.next();

            sistemaLogin.fazerLogin(login, senha);

        } catch (LoginInvalidoException e){
            System.out.println("Acesso Negado: Credenciais incorretas");
        }

        scan.close();

    }
}
