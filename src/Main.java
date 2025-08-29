import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco =  new Banco();

        Cliente cliente1 =  new Cliente("João");
        Cliente cliente2 =  new Cliente("Maria");

        Conta contaCorrente1 = cliente1.criarContaCorrente();
        Conta contaPoupanca1 = cliente1.criarContaPoupanca();
        Conta contaCorrente2 = cliente2.criarContaPoupanca();

        // Adicionar contas ao banco
        banco.adicionarConta(contaCorrente1);
        banco.adicionarConta(contaPoupanca1);
        banco.adicionarConta(contaCorrente2);

        // Realiza transações
        contaCorrente1.depositar(100);
        contaCorrente1.transferir(50, contaPoupanca1);
        contaCorrente2.depositar(200);
        contaCorrente2.sacar(50);

        // Realiza buscas e exibe os resultados
        System.out.println(banco.buscarContaPorId(1));
        System.out.println(banco.buscarContaPorCliente(cliente1));
        System.out.println(banco.buscarContaPorNomeCliente("Maria"));

        // Exclui conta de id igual a 3
        banco.excluirContaPorId(3);

        // Exibe todas as contas
        banco.exibirContas();
    }
}
