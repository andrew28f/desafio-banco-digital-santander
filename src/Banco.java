import Exceptions.AccountsNotFoundException;
import Exceptions.NoAccountsException;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void excluirContaPorId(int id) {
        Conta conta = buscarContaPorId(id);
        contas.remove(conta);
    }

    public void exibirContas() {
        contas.forEach(System.out::println);
    }

    public Conta buscarContaPorId(int id) {
        verificaSeContasEstaVazia();
        return contas.stream()
                .filter(c -> c.getId() == id)
                .findAny()
                .orElseThrow(() -> new AccountsNotFoundException("Não existe nenhuma conta com este ID: " + id));
    }

    public List<Conta> buscarContaPorCliente(Cliente cliente) {
        verificaSeContasEstaVazia();

        // Filtra contas do cliente
        List<Conta> contasPorCliente = contas.stream()
                .filter(c -> c.getCliente().equals(cliente))
                .toList();

        // Retorna contas encontradas, caso contrário, lança uma exceção
        if (contasPorCliente.isEmpty()) {
            throw new AccountsNotFoundException("Não existe nenhuma conta referente este cliente: " + cliente);
        } else {
            return contasPorCliente;
        }
    }

    public List<Conta> buscarContaPorNomeCliente(String nomeCliente) {
        verificaSeContasEstaVazia();

        // Filtra contas pelo nome do cliente
        List<Conta> contasPorNomeCliente = contas.stream()
                .filter(c -> c.getCliente().getNome().equalsIgnoreCase(nomeCliente))
                .toList();

        // Retorna contas encontradas, caso contrário, lança uma exceção
        if (contasPorNomeCliente.isEmpty()) {
            throw new AccountsNotFoundException("Não existe nenhuma conta com esse nome: " + nomeCliente);
        } else {
            return contasPorNomeCliente;
        }
    }

    private void verificaSeContasEstaVazia() {
        if (contas.isEmpty()) throw new NoAccountsException("Não existe nenhuma conta criada.");
    }
}
