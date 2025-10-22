public class Agendamento {
       Cliente cliente;
       Servico servico;
       String data;
       String status;

     public Agendamento( Cliente cliente,Servico servico, String data, String status){
         this.cliente = cliente;
         this.servico = servico;
         this.data = data;
         this.status = status;
     }

    void exibirDetalhes(){
        System.out.println("\n--- Detalhes do Agendamento ---");
        cliente.exibirDados();
        servico.exibirDados();
        System.out.println("Data: " + data);
        System.out.println("Status: " + status);
    }
}
