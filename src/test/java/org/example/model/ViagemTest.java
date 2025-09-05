package org.example.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


public class ViagemTest {
    @Test
    void testDuracaoHoras(){
        Estacao origem = new Estacao("Estacao A", "Cidade A");
        Estacao destino = new Estacao("Estacao B", "Cidade B");
        LocalDateTime partida = LocalDateTime.of(2024, 6, 1, 10, 30);
        LocalDateTime chegada = LocalDateTime.of(2024, 6, 1, 15, 36);
        Trem trem = new Trem("Trem 1", 200);
        Viagem viagem = new Viagem(origem, destino, partida, chegada, trem);
        assertEquals(5, viagem.duracaoHoras().getHour());
    }

    @Test
    void testLocalIsDiferent( ){
        Estacao origem = new Estacao("Estacao A", "Cidade A");
        Estacao destino = new Estacao("Estacao B", "Cidade B");
        LocalDateTime partida = LocalDateTime.of(2024, 6, 1, 10, 30);
        LocalDateTime chegada = LocalDateTime.of(2024, 6, 1, 15, 36);
        Trem trem = new Trem("Trem 1", 200);
        Viagem viagem = new Viagem(origem, destino, partida, chegada, trem);
        assertNotEquals(viagem.getDestino().getNome(), viagem.getOrigem().getNome());
    }
}
