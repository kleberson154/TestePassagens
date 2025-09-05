package org.example.model;

public class Trem {
    private String codigo;
    private int capacidade;
    private int ocupacaoAtual;

    public Trem(String codigo, int capacidade) {
        this.codigo = codigo;
        this.capacidade = capacidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getOcupacaoAtual() {
        return ocupacaoAtual;
    }

    public boolean temVagas(){
        return ocupacaoAtual < capacidade;
    }

    public void embarcarPassageiro(){
        if(temVagas()){
            ocupacaoAtual++;
        } else {
            throw new IllegalStateException("O Trem esta cheio");
        }
    }

    public void desembarcarPassageiro(){
        if(ocupacaoAtual > 0){
            ocupacaoAtual--;
        } else {
            throw new IllegalStateException("O Trem esta vazio");
        }
    }
}
