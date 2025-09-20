public class Reserva {
    private Usuario usuario;
    private Recurso recurso;
    private int numeroPessoas;
    private String dia;
    private boolean confirmada;

    public Reserva(Usuario usuario, Recurso recurso, int numeroPessoas, String dia) {
        this.usuario = usuario;
        this.recurso = recurso;
        this.numeroPessoas = numeroPessoas;
        this.dia = dia;
        this.confirmada = false;
    }

    // Confirmar reserva usando lista simples
    public String confirmar(Reserva[] reservas, int contador) {
        boolean disponivel = true;
        for (int i = 0; i < contador; i++) {
            // verifica se a mesma mesa já está reservada no mesmo dia
            if (reservas[i].getRecurso().getNome().equals(this.recurso.getNome())
                    && reservas[i].getDia().equals(this.dia)
                    && reservas[i].isConfirmada()) {
                disponivel = false;
                break;
            }
        }

        if (disponivel) {
            this.confirmada = true;
            return "✅ Reserva confirmada para " + usuario.getNome() +
                    " no dia " + dia + " na " + recurso.getNome() +
                    " para " + numeroPessoas + " pessoas.";
        } else {
            return "❌ Dia indisponível. Favor escolher outro dia.";
        }
    }

    public String getDia() { return dia; }
    public boolean isConfirmada() { return confirmada; }
    public Recurso getRecurso() { return recurso; }
}
