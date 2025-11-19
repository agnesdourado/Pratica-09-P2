package exercicio2;

public class SistemaLogin {

    private String senhaSecreta;

    public SistemaLogin(){
        this.senhaSecreta = "123456";
    }

    public String getSenhaSecreta() {
        return senhaSecreta;
    }

    public void fazerLogin(String usuario, String senha) throws LoginInvalidoException {

        if(senhaSecreta.equals(senha)){
            System.out.println("Senha correta. Bem-Vindo!");
        } else {
            throw new LoginInvalidoException();
        }

    }

}
