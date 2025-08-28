public class Login {
    private String email;
    private String senha;

    public Login() {}

    public Login(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public void realizarLogin() {
        System.out.println("Realizando login com email: " + email);
    }
}
