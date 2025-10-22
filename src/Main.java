import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Servico> servicos = new ArrayList<>();
        ArrayList<Agendamento> agendamentos = new ArrayList<>();

        Cliente cliente = new Cliente("Joao","11-90000-0000");
        Cliente clienteDois = new Cliente("Paulo","11-91111-1111");
        clientes.add(cliente);
        clientes.add(clienteDois);

        Servico servico = new Servico("Barba",23);
        Servico servicoDois = new Servico("Cabelo",30);
        servicos.add(servico);
        servicos.add(servicoDois);

        Agendamento ag1 = new Agendamento(cliente, servico, "21/10/2025", "Agendado");
        Agendamento ag2 = new Agendamento(clienteDois, servicoDois, "22/10/2025", "Concluído");
        agendamentos.add(ag1);
        agendamentos.add(ag2);

        System.out.println("AGENDAMENTOS DA BARBEARIA: ");
        for (Agendamento g: agendamentos){
            g.exibirDetalhes();
        }
    }
}
