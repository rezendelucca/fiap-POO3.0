package br.com.fiapride.main;

import br.com.fiapride.model.veiculos;

public class main {
    public static void main(String[] args) {
        System.out.println("Iniciando o sistema: ");
        veiculos v1 = new veiculos("Carlos", "ABC-1234", -10);
        v1.adicionar(100);
        v1.gasta(10);
        System.out.println("Dono: " + v1.getIndividuo());
        System.out.println("placa:" + v1.getPl());
        System.out.println("Gasolina:" + v1.getGas());


    }
}
