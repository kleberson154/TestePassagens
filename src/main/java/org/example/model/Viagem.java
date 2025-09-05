package org.example.model;

import java.time.LocalDateTime;

public class Viagem {
    private Estacao origem;
    private Estacao destino;
    private LocalDateTime partida;
    private LocalDateTime chegada;
    private Trem trem;

    public Viagem(Estacao origem, Estacao destino, LocalDateTime partida, LocalDateTime chegada, Trem trem) {
        this.origem = origem;
        this.destino = destino;
        this.partida = partida;
        this.chegada = chegada;
        this.trem = trem;
    }

    public Estacao getOrigem() {
        return origem;
    }

    public Estacao getDestino() {
        return destino;
    }

    public LocalDateTime getPartida() {
        return partida;
    }

    public LocalDateTime getChegada() {
        return chegada;
    }

    public Trem getTrem() {
        return trem;
    }

    public LocalDateTime duracaoHoras(){
        return chegada.minusHours(partida.getHour());
    }
}
