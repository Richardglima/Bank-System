package maratona.projetos.contabancaria.dominio;

public class SistemaBancario {
    Conta contas[] = new Conta[10];
    int quantidadeContas = 0;

    public void cadastrarConta(int numeroConta, double saldo, String titular, String tipoConta) {
        if (quantidadeContas < 10) {

            contas [quantidadeContas] = new Conta(numeroConta, saldo, titular, tipoConta);

            quantidadeContas++;
        } else {
            System.out.println("Limite de contas atingido.");
        }
    }

    public Conta encontrarConta(int numeroConta) {
        for (int i = 0; i < quantidadeContas; i++) {

            if (contas[i].getNumeroConta() == numeroConta) {
                System.out.println("Conta encontrada!");
                contas[i].exibirInformacoes();
                return contas[i];
            }
        }
        System.out.println("Conta não encontrada.");
        return null;
    }

}




