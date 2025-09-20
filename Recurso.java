// Classe abstrata (ABSTRAÇÃO)
public abstract class Recurso {
    private String nome;

    public Recurso(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    // Método abstrato → POLIMORFISMO
    public abstract void exibirDetalhes();
}