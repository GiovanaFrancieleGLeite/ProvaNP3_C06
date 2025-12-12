package Itens;

public class Vestuario extends Itens {
    protected int tamanho;

    public Vestuario(String nome, double preco, int estoque, int tamanho){
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.tamanho = tamanho;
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

}
