// Subclasse Mesa (HERANÇA + POLIMORFISMO)
public class Mesa extends Recurso {
    private int capacidade;

    public Mesa(String nome, int capacidade) {
        super(nome);
        this.capacidade = capacidade;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Mesa: " + getNome() + " | Capacidade: " + capacidade + " pessoas");
    }
}
