public class Gasto {
    private double valor;
    private String dataHora;
    private String descricaoGasto;

    public Gasto() {}

    public Gasto(double valor, String dataHora, String descricaoGasto) {
        this.valor = valor;
        this.dataHora = dataHora;
        this.descricaoGasto = descricaoGasto;
    }

    public void registrarGasto() {
        System.out.println("Registrando gasto: " + descricaoGasto + " no valor de R$" + valor);
    }

    public void exibirGasto() {
        System.out.println("Gasto: " + descricaoGasto + " | Data: " + dataHora + " | Valor: R$" + valor);
    }
}
