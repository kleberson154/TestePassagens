package org.example.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class BilheteTest {
    @Test
    void testCalcularPreco(){
        //Menor de Idade -> Aplica desconto
        Passageiro p1 = new Passageiro("Joao", 10, "123456789");
        //Adulto -> Nao Aplica desconto
        Passageiro p2 = new Passageiro("Maria", 25, "123456789");

        //Viagem 1
        Estacao origem = new Estacao("Estacao A", "Cidade A");
        Estacao destino = new Estacao("Estacao B", "Cidade B");
        LocalDateTime partida = LocalDateTime.of(2024, 6, 1, 10, 30);
        LocalDateTime chegada = LocalDateTime.of(2024, 6, 1, 15, 36);
        Trem trem = new Trem("Trem 1", 200);
        Viagem viagem = new Viagem(origem, destino, partida, chegada, trem);

        //Viagem 2
        Estacao origem2 = new Estacao("Estacao C", "Cidade C");
        Estacao destino2 = new Estacao("Estacao D", "Cidade D");
        LocalDateTime partida2 = LocalDateTime.of(2024, 7, 1, 10, 30);
        LocalDateTime chegada2 = LocalDateTime.of(2024, 7, 1, 15, 36);
        Trem trem2 = new Trem("Trem 2", 200);
        Viagem viagem2 = new Viagem(origem2, destino2, partida2, chegada2, trem2);

        Bilhete bilhete1 = new Bilhete(p1, viagem, 100.0);
        Bilhete bilhete2 = new Bilhete(p2, viagem2, 100.0);

        //Aplica desconto logo nao pode ser igual
        assertNotEquals(bilhete1.getPrecoBase(), bilhete1.calcularPreco());
        //Nao Aplica desconto logo tem que ser igual
        assertEquals(bilhete2.getPrecoBase(), bilhete2.calcularPreco());
    }

    @Test
    void testValidarEmbarque(){
        Passageiro p1 = new Passageiro("Joao", 10, "123456789");

        //Viagem 1
        Estacao origem = new Estacao("Estacao A", "Cidade A");
        Estacao destino = new Estacao("Estacao B", "Cidade B");
        LocalDateTime partida = LocalDateTime.of(2024, 6, 1, 10, 30);
        LocalDateTime chegada = LocalDateTime.of(2024, 6, 1, 15, 36);
        Trem trem = new Trem("Trem 1", 1); // Capacidade para 1 passageiro
        Viagem viagem = new Viagem(origem, destino, partida, chegada, trem);

        Bilhete bilhete1 = new Bilhete(p1, viagem, 100.0);

        // Primeiro embarque deve ser bem-sucedido
        bilhete1.validarEmbarque();
        assertEquals(1, trem.getOcupacaoAtual());

        // Segundo embarque deve lançar exceção devido à falta de vagas
        try {
            bilhete1.validarEmbarque();
        } catch (IllegalStateException e) {
            assertEquals("Nao ha vagas disponiveis para esta viagem", e.getMessage());
        }
    }
}
