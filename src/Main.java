public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Maria Jose", "10/03/1980", "Feminino", "maria.jose@xxx.com", "123");
        usuario.atualizarPerfil();

        Login login = new Login("maria.jose@xxx.com", "123");
        login.realizarLogin();

        Gasto gasto = new Gasto(150.75, "21/08/2025 10:00", "Supermercado");
        gasto.registrarGasto();
        gasto.exibirGasto();

        Investimento investimento = new Investimento("Renda Fixa", "CDB Banco X", "Banco X",2000.00, "01/08/2025", "01/08/2026");
        investimento.aplicar();
        investimento.consultarRendimento();

        Recebimento recebimento = new Recebimento(3500.00, "20/08/2025", "Salário");
        recebimento.registrarRecebimento();
        recebimento.exibirTransacao();

        ObjetivoFinanceiro objetivo = new ObjetivoFinanceiro("Comprar Carro","Economizar para um carro novo",50000.00, "21/08/2030");
        objetivo.adicionarValor(2000.00);
        objetivo.verificarProgresso();
    }
}