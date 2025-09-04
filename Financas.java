import java.util.ArrayList;
import java.util.List;

interface Transacao {
    double getValor();
    String getDescricao();
}

class Receita implements Transacao {
    private String descricao;
    private double valor;

    public Receita(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public double getValor() { return valor; }
    public String getDescricao() { return descricao; }
}

class Despesa implements Transacao {
    private String descricao;
    private double valor;

    public Despesa(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public double getValor() { return -valor; }
    public String getDescricao() { return descricao; }
}

 class MainFinanceiro {
    public static void main(String[] args) {
        List<Transacao> transacoes = new ArrayList<>();

        transacoes.add(new Receita("Salário", 3000));
        transacoes.add(new Despesa("Aluguel", 1200));
        transacoes.add(new Despesa("Supermercado", 600));

        double saldo = 0;
        for (Transacao t : transacoes) {
            saldo += t.getValor();
            System.out.println(t.getDescricao() + ": R$ " + t.getValor());
        }

        System.out.println("Saldo final: R$ " + saldo);
    }
}
