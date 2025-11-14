public class Peca {

    private String nome;
    private String movimento;
    private String descricao;

    public Peca() {

    }

    public Peca(String nome, String movimento, String descricao) {
        this.nome = nome;
        this.movimento = movimento;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getMovimento() {
        return movimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void mostrarMovimento() {
        System.out.println("Movimento da peça " + nome + ": " + movimento);
    }

    public void descrever() {
        System.out.println("Descrição da peça " + nome + ": " + descricao);
    }
}
