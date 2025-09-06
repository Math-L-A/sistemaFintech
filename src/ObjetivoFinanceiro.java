public class ObjetivoFinanceiro extends AplicacaoFinanceira {
    private String descricaoObjetivo;
    private String dataMeta;

    public ObjetivoFinanceiro() {}

    public ObjetivoFinanceiro(String nomeObjetivo, String descricaoObjetivo, double valorObjetivo, String dataMeta) {
        super(nomeObjetivo, valorObjetivo);
        this.descricaoObjetivo = descricaoObjetivo;
        this.dataMeta = dataMeta;
    }

    public void verificarProgresso() {
        System.out.println("Verificando progresso do objetivo: " + getNome());
    }

    public void adicionarValor(double valor) {
        setValor(getValor() + valor);
        System.out.println("Adicionando R$" + valor + " ao objetivo: " + getNome() +
                " | Total acumulado: R$" + getValor());
    }
}