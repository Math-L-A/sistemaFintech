public class AplicacaoFinanceira {
    private String nome;
    private double valor;

    public AplicacaoFinanceira() {}

    public AplicacaoFinanceira(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void exibirAplicacao() {
        System.out.println("Aplicação: " + nome + " | Valor: R$" + valor);
    }
}
