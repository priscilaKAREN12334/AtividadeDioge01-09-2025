import java.util.ArrayList;
import java.util.List;

interface Investimento {
    double calcularRetorno();
    String getNome();
}

class RendaFixa implements Investimento {
    private String nome;
    private double valorAplicado;
    private double taxaJuros; // anual %

    public RendaFixa(String nome, double valorAplicado, double taxaJuros) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.taxaJuros = taxaJuros;
    }

    @Override
    public double calcularRetorno() {
        return valorAplicado * (taxaJuros / 100);
    }

    @Override
    public String getNome() { return nome; }
}

class Acoes implements Investimento {
    private String nome;
    private double valorAplicado;
    private double variacao; // pode ser positivo ou negativo

    public Acoes(String nome, double valorAplicado, double variacao) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.variacao = variacao;
    }

    @Override
    public double calcularRetorno() {
        return valorAplicado * (variacao / 100);
    }

    @Override
    public String getNome() { return nome; }
}

class MainInvestimento {
    public static void main(String[] args) {
        List<Investimento> investimentos = new ArrayList<>();

        investimentos.add(new RendaFixa("CDB Banco X", 5000, 10));
        investimentos.add(new Acoes("Petrobras", 2000, -5));
        investimentos.add(new Acoes("Vale", 3000, 8));

        double retornoTotal = 0;
        for (Investimento inv : investimentos) {
            double retorno = inv.calcularRetorno();
            retornoTotal += retorno;
            System.out.println(inv.getNome() + " -> Retorno: R$ " + retorno);
        }

        System.out.println("Retorno total: R$ " + retornoTotal);
    }
}
