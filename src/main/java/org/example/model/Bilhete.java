package org.example.model;

public class Bilhete {
    private Passageiro passageiro;
    private Viagem viagem;
    private double precoBase;

    public Bilhete(Passageiro passageiro, Viagem viagem, double precoBase) {
        this.passageiro = passageiro;
        this.viagem = viagem;
        this.precoBase = precoBase;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public Viagem getViagem() {
        return viagem;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public double calcularPreco(){
        if (!viagem.getTrem().temVagas()){
            throw new IllegalStateException("Nao ha vagas disponiveis para esta viagem");
        }

        if(passageiro.temDesconto()){
            return precoBase * 0.8; // 20% de desconto
        }
        return precoBase;
    }

    public void validarEmbarque(){
        if(!viagem.getTrem().temVagas()){
            throw new IllegalStateException("Nao ha vagas disponiveis para esta viagem");
        }
        viagem.getTrem().embarcarPassageiro();
    }
}
