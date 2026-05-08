package br.edu.fatecpg.produto.view;
import br.edu.fatecpg.produto.model.*;

public class Main {

    public static void main(String[] args) {

        Produto p1 = new Produto("Caderno 10 matérias básico");
        Produto p2 = new Produto("Kit Caneta Bic 3", 20.0);
        Produto p3 = new Produto("Monitor Gamer", 1200.0, 10);

        p1.mostrarInformacoes();
        p2.mostrarInformacoes();
        p3.mostrarInformacoes();
    }
}