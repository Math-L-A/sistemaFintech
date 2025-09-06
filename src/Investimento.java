public class Investimento extends AplicacaoFinanceira {
    private String tipoInvestimento;
    private String nomeBanco;
    private String dataAplicacao;
    private String dataVencimento;

    public Investimento() {}

    public Investimento(String tipoInvestimento, String nomeAplicacao, String nomeBanco, double valorInvestimento, String dataAplicacao, String dataVencimento) {
        super(nomeAplicacao, valorInvestimento);
        this.tipoInvestimento = tipoInvestimento;
        this.nomeBanco = nomeBanco;
        this.dataAplicacao = dataAplicacao;
        this.dataVencimento = dataVencimento;
    }

    public void aplicar() {
        System.out.println("Aplicando investimento de R$" + getValor() + " no banco " + nomeBanco);
    }

    public void consultarRendimento() {
        System.out.println("Consultando rendimento do investimento: " + getNome());
    }
}