public abstract sealed class Conta permits ContaCorrente, ContaPoupanca {

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int id;
    protected double saldo;
    protected Cliente cliente;

    public Conta(Cliente cliente) {
        this.agencia = AGENCIA_PADRAO;
        this.id = SEQUENCIAL++;
        this.cliente = cliente;
    }

    public void sacar(double valor) {
        if (valor > saldo || valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        saldo -= valor;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        if (valor > this.saldo || valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    public int getAgencia() {
        return agencia;
    }

    public int getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return String.format(
                "{Agência: %d, Id: %d, Saldo: %.2f, Cliente: %s}",
                agencia, id, saldo, cliente.getNome()
        );
    }
}
