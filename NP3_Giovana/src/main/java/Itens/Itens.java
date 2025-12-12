package Itens;

import Carrinho.Carrinho;
import Interface.AplicarDesconto;

public abstract class Itens implements AplicarDesconto {
    protected String nome;
    protected double preco;
    protected int estoque;

    public Carrinho carrinho;


    //Construtor
    public Itens(String nome, double preco, int estoque){
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }


    public boolean verificarEstoque(int quantidade){
        if(this.estoque >= quantidade){
            return true;
        }else {
            return false;
        }
    }


    public void mostrarInfo(){
        System.out.println("==========PRODUTO==========");
        System.out.println("Nome" + this.nome);
        System.out.println("Preco: " + this.preco);
        System.out.println("Estoque: " + this.estoque);
    }



    public double aplicarDesconto(double porcentagem){
        if(porcentagem>= 0 && porcentagem <= 1) {
            System.out.println("Desconto sendo aplicado");
        }
        else{
            System.out.println("Não é possível aplicar o desconto");
        }
    }
}
