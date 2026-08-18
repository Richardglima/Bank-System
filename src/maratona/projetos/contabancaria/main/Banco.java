package maratona.projetos.contabancaria.main;

import maratona.projetos.contabancaria.dominio.Conta;
import maratona.projetos.contabancaria.dominio.SistemaBancario;

public class Banco {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao sistema bancário!");

        SistemaBancario sistemaBancario = new SistemaBancario();

        sistemaBancario.cadastrarConta(107, 1000.0, "João Silva", "Corrente");
        sistemaBancario.cadastrarConta(405, 500.0, "Maria Souza", "Poupança");
        sistemaBancario.cadastrarConta(744, 2000.0, "Carlos Oliveira", "Corrente");
        sistemaBancario.cadastrarConta(257, 1500.0, "Ana Santos", "Poupança");

        Conta conta = sistemaBancario.encontrarConta(744);
        conta.depositar(500.0);
        conta.consultarSaldo();

        conta.sacar(300.0);
        conta.consultarSaldo();

        conta.transferir(sistemaBancario.encontrarConta(405), 200.0);

        sistemaBancario.encontrarConta(405).consultarSaldo();



        sistemaBancario.encontrarConta(107).consultarSaldo();
        conta.depositar(500.0);
        conta.consultarSaldo();

        conta.sacar(100.0);
        conta.consultarSaldo();

        conta.transferir(sistemaBancario.encontrarConta(257), 200.0);

        sistemaBancario.encontrarConta(257).consultarSaldo();

        sistemaBancario.encontrarConta(107).consultarSaldo();

        conta.sacar(30000.0);

        conta.transferir(sistemaBancario.encontrarConta(405), 20000.0);

        sistemaBancario.encontrarConta(415).consultarSaldo();



    }
}
