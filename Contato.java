abstract class Contato {
    protected String nome;
    protected String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public abstract void exibirContato();
}

class ContatoPessoal extends Contato {
    public ContatoPessoal(String nome, String telefone) {
        super(nome, telefone);
    }

    @Override
    public void exibirContato() {
        System.out.println("Contato Pessoal -> Nome: " + nome + ", Tel: " + telefone);
    }
}

class ContatoProfissional extends Contato {
    private String empresa;

    public ContatoProfissional(String nome, String telefone, String empresa) {
        super(nome, telefone);
        this.empresa = empresa;
    }

    @Override
    public void exibirContato() {
        System.out.println("Contato Profissional -> Nome: " + nome + ", Tel: " + telefone + ", Empresa: " + empresa);
    }
}

class MainContato {
    public static void main(String[] args) {
        Contato amigo = new ContatoPessoal("Maria", "99999-1111");
        Contato colega = new ContatoProfissional("João", "98888-2222", "Tech Ltda");

        amigo.exibirContato();
        colega.exibirContato();
    }
}
