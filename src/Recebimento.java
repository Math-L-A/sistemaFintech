public class Recebimento {
    private double valorRecebimento;
    private String dataRecebimento;
    private String descricaoRecebimento;

    public Recebimento() {}

    public Recebimento(double valorRecebimento, String dataRecebimento, String descricaoRecebimento) {
        this.valorRecebimento = valorRecebimento;
        this.dataRecebimento = dataRecebimento;
        this.descricaoRecebimento = descricaoRecebimento;
    }

    public void registrarRecebimento() {
        System.out.println("Recebimento registrado: " + descricaoRecebimento + " | Valor: R$" + valorRecebimento);
    }
}
