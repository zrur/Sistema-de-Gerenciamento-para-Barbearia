public class Servico {
    String nome;
    double preco;

    public Servico(String nome,double preco){
        this.nome = nome;
        this.preco = preco;
    }
    void exibirDados(){
        System.out.println("Serviço: " + nome + " | preço: " + preco);
    }
}
