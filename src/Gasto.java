public class Gasto extends Transacao {

    public Gasto() {}

    public Gasto(double valor, String dataHora, String descricaoGasto) {
        super(valor, dataHora, descricaoGasto); // chama o construtor da superclasse
    }

    public void registrarGasto() {
        System.out.println("Registrando gasto: " + getDescricao() + " no valor de R$" + getValor());
    }

    public void exibirGasto() {
        System.out.println("Gasto: " + getDescricao() + " | Data: " + getData() + " | Valor: R$" + getValor());
    }
}
