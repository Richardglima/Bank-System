package maratona.projetos.contabancaria.dominio;

public class Conta {
    private int numeroConta;
    private double saldo;
    private String titular;
    private String tipoConta;

    public Conta(int numeroConta, double saldo, String titular, String tipoConta) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.titular = titular;
        this.tipoConta = tipoConta;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Valor de " + valor + " depositado com sucesso.");
    }

    public void sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Valor de " + valor + " sacado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void consultarSaldo() {
        System.out.println("Saldo atual: " + this.saldo);
    }

    public void transferir(Conta contaDestino, double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            contaDestino.depositar(valor);
            System.out.println("Transferência de " + valor + " realizada para a conta " + contaDestino.getNumeroConta());
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Extrato da conta " + this.numeroConta + ":");
        System.out.println("Titular: " + this.titular);
        System.out.println("Tipo de conta: " + this.tipoConta);
        System.out.println("Saldo atual: " + this.saldo);
        System.out.println("-----------------------------");
    }

}



