package maratona.projetos.contabancaria.main;

import maratona.projetos.contabancaria.dominio.Cliente;
import maratona.projetos.contabancaria.dominio.Conta;
import maratona.projetos.contabancaria.dominio.SistemaBancario;

public class Banco {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao sistema bancário!");

        SistemaBancario sistemaBancario = new SistemaBancario();
        Cliente cliente1 = new Cliente("João", "123.456.789-00", 30);
        Cliente cliente2 = new Cliente("Matheus", "321.654.987-00", 35);
        Cliente cliente3 = new Cliente("Ana", "123.788.332-08", 32);
        sistemaBancario.cadastrarConta(1, 1000.0, cliente1, "Corrente");
        sistemaBancario.cadastrarConta(2, 1500.0, cliente2, "Poupança");
        sistemaBancario.cadastrarConta(3, 2000.0, cliente3, "Corrente");

        sistemaBancario.encontrarConta(1);
        sistemaBancario.encontrarConta(2);
        sistemaBancario.encontrarConta(3);







    }
}
