public class ObjetivoFinanceiro {
    private String nomeObjetivo;
    private String descricaoObjetivo;
    private double valorObjetivo;
    private String dataMeta;

    public ObjetivoFinanceiro() {}

    public ObjetivoFinanceiro(String nomeObjetivo, String descricaoObjetivo, double valorObjetivo, String dataMeta) {
        this.nomeObjetivo = nomeObjetivo;
        this.descricaoObjetivo = descricaoObjetivo;
        this.valorObjetivo = valorObjetivo;
        this.dataMeta = dataMeta;
    }

    public void verificarProgresso() {
        System.out.println("Verificando progresso do objetivo: " + nomeObjetivo);
    }

    public void adicionarValor(double valor) {
        System.out.println("Adicionando R$" + valor + " ao objetivo: " + nomeObjetivo);
    }
}