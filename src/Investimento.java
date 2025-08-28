public class Investimento {
    private String tipoInvestimento;
    private String nomeAplicacao;
    private String nomeBanco;
    private double valorInvestimento;
    private String dataAplicacao;
    private String dataVencimento;

    public Investimento() {}

    public Investimento(String tipoInvestimento, String nomeAplicacao, String nomeBanco, double valorInvestimento, String dataAplicacao, String dataVencimento) {
        this.tipoInvestimento = tipoInvestimento;
        this.nomeAplicacao = nomeAplicacao;
        this.nomeBanco = nomeBanco;
        this.valorInvestimento = valorInvestimento;
        this.dataAplicacao = dataAplicacao;
        this.dataVencimento = dataVencimento;
    }

    public void aplicar() {
        System.out.println("Aplicando investimento de R$" + valorInvestimento + " no banco " + nomeBanco);
    }

    public void consultarRendimento() {
        System.out.println("Consultando rendimento do investimento: " + nomeAplicacao);
    }
}
