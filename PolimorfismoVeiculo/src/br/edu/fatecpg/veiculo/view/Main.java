package br.edu.fatecpg.veiculo.view;
import br.edu.fatecpg.veiculo.model.Veiculo;
import br.edu.fatecpg.veiculo.model.Carro;
import br.edu.fatecpg.veiculo.model.Bicicleta;

public class Main {

    public static void main(String[] args) {

        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();

        carro.mover();
        bicicleta.mover();
    }
}