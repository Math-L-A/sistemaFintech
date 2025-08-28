public class Usuario {
    private String nomeCompleto;
    private String dataNascimento;
    private String genero;
    private String email;
    private String senha;

    public Usuario() {}

    public Usuario(String nomeCompleto, String dataNascimento, String genero, String email, String senha) {
        this.nomeCompleto = nomeCompleto;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.email = email;
        this.senha = senha;
    }

    public void atualizarPerfil() {
        System.out.println("Atualizando perfil do usuário: " + nomeCompleto);
    }
}