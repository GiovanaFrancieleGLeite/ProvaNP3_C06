import Carrinho.Carrinho;
import Itens.Itens;
import Itens.Vestuario;


public class Main {
    public static void main(String[] args) {

        Carrinho car1 = new Carrinho();

        Vestuario blusa = new Vestuario("Blusa,", 20, 50, 30);
        Vestuario calca = new Vestuario("calca", 40, 40, 42);
        Vestuario sapato = new Vestuario("tenis", 70, 20, 36);

        car1.adicionarItens(blusa, 5);
        car1.adicionarItens(calca, 2);
        car1.adicionarItens(sapato,1);



    }
}
