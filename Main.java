public class Main {
    public static void main(String[] args) {
        // Criando usuários
        Usuario usuario1 = new Usuario("Ana", "99999-8888");
        Usuario usuario2 = new Usuario("Thaynara", "98888-7777");

        // Criando recurso (Mesa)
        Recurso mesa1 = new Mesa("Mesa 5", 4);

        // Exibindo detalhes da mesa
        mesa1.exibirDetalhes();

        // Array de reservas (máximo de 10 reservas)
        Reserva[] reservas = new Reserva[10];
        int contador = 0;

        // Primeiro usuário tenta reservar
        Reserva reserva1 = new Reserva(usuario1, mesa1, 3, "21/09/2025");
        String resultado1 = reserva1.confirmar(reservas, contador);
        System.out.println(resultado1);
        if (reserva1.isConfirmada()) {
            reservas[contador] = reserva1;
            contador++;
        }

        // Segundo usuário tenta reservar no mesmo dia
        Reserva reserva2 = new Reserva(usuario2, mesa1, 2, "21/09/2025");
        String resultado2 = reserva2.confirmar(reservas, contador);
        System.out.println(resultado2);
        if (reserva2.isConfirmada()) {
            reservas[contador] = reserva2;
            contador++;
        }
    }
}