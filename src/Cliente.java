public class Cliente {
    String nome;
    String telefone;

    public Cliente(String nome, String telefone){
        this.nome = nome;
        this.telefone = telefone;
    }
    void exibirDados() {
        System.out.println("Cliente: " + nome + " | Telefone: " + telefone);
    }
}
