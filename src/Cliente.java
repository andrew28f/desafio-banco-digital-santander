import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private List<Conta> contas;

    public Cliente(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public Conta criarContaCorrente() {
        Conta novaConta = new ContaCorrente(this);
        this.contas.add(novaConta);
        return novaConta;
    }

    public Conta criarContaPoupanca() {
        Conta novaConta = new ContaPoupanca(this);
        this.contas.add(novaConta);
        return novaConta;
    }

    public List<Conta> getConta() {
        return contas;
    }

    public String getNome() {
        return nome;
    }
}
