package org.example.model;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;

public class EstacaoTest {
    @Test
    void testGetNome(){
        Estacao estacao = new Estacao("Central", "Sao Paulo");
        assertEquals("Central", estacao.getNome());
    }

    @Test
    void testGetCidade(){
        Estacao estacao = new Estacao("Central", "Sao Paulo");
        assertEquals("Sao Paulo", estacao.getCidade());
    }
}
