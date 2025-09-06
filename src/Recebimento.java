public class Recebimento extends Transacao {

    public Recebimento() {}

    public Recebimento(double valor, String data, String descricao) {
        super(valor, data, descricao);
    }

    public void registrarRecebimento() {
        System.out.println("Recebimento registrado: " + getDescricao() + " | Valor: R$" + getValor());
    }
}