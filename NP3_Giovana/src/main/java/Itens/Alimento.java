package Itens;

public class Alimento extends Itens{
    protected String validade;


    //Construtor
    public Alimento(String nome, double preco, int estoque, String validade){
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.validade = validade;
    }

    // NO UML foi pedido para colocar o função mostrarInfo, mas a função existe, pois ela está herdando da mãe
    //Mas o caso filho quero que a mensagem apareça diferente na tela, esssa é a forma que ele deve sobrescrever
    /*
    public void mostrarInfo(){
        System.out.println("==========PRODUTO==========");
        System.out.println("Nome" + this.nome);
        System.out.println("Preco: " + this.preco);
        System.out.println("Estoque: " + this.estoque);
    }
     */
}
