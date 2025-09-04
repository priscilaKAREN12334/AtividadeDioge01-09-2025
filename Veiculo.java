// Classe abstrata Veiculo 
abstract class Veiculo {
    protected String modelo;
    protected int ano;

    public Veiculo(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public abstract void mover();

    public void exibirInfo() {
        System.out.println("Modelo: " + modelo + " | Ano: " + ano);
    }
}

// Subclasse Carro
class Carro extends Veiculo {
    public Carro(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void mover() {
        System.out.println("O carro está dirigindo na estrada.");
    }
}

// Subclasse Moto
class Moto extends Veiculo {
    public Moto(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void mover() {
        System.out.println("A moto está acelerando na pista.");
    }
}

// Classe principal com os dados mais importantes 
 class Main {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Fusca", 1975);
        Veiculo moto = new Moto("Honda CG", 2022);

        carro.exibirInfo();
        carro.mover();

        System.out.println("-----------------------");

        moto.exibirInfo();
        moto.mover();
    }
}
