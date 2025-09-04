abstract class Dispositivo {
    protected String marca;
    protected String modelo;

    public Dispositivo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public abstract void ligar();
    public abstract void desligar();

    public void exibirInfo() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo);
    }
}

class Computador extends Dispositivo {
    public Computador(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Computador iniciando o sistema operacional...");
    }

    @Override
    public void desligar() {
        System.out.println("Computador desligando...");
    }
}

class Smartphone extends Dispositivo {
    public Smartphone(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Smartphone ligando a tela...");
    }

    @Override
    public void desligar() {
        System.out.println("Smartphone desligando...");
    }
}

 class MainDispositivo {
    public static void main(String[] args) {
        Dispositivo pc = new Computador("Dell", "Inspiron");
        Dispositivo celular = new Smartphone("Samsung", "Galaxy S23");

        pc.exibirInfo();
        pc.ligar();

        celular.exibirInfo();
        celular.ligar();
    }
}
