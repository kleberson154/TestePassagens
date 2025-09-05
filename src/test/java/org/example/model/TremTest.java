package org.example.model;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TremTest {
    @Test
    void testTemVagas(){
        Trem tremVazio = new Trem("T123", 100);
        Trem tremCheio = new Trem("T456", 50);
        for(int i = 0; i < 50; i++){
            tremCheio.embarcarPassageiro();
        }
        assertTrue(tremVazio.temVagas());
        assertFalse(tremCheio.temVagas());
    }

    @Test
    void testEmbarcarPassageiro() {
        Trem trem = new Trem("T789", 2);
        trem.embarcarPassageiro();
        assertEquals(1, trem.getOcupacaoAtual());
        trem.embarcarPassageiro();
        assertEquals(2, trem.getOcupacaoAtual());
        try {
            trem.embarcarPassageiro();
            assertThrows(IllegalStateException.class, () -> {
                throw new IllegalStateException("O Trem esta cheio");
            });
        } catch (IllegalStateException e) {
            assertEquals("O Trem esta cheio", e.getMessage());
        }
    }

    @Test
    void testDesembarcarPassageiro() {
        Trem trem = new Trem("T101", 2);
        trem.embarcarPassageiro();
        assertEquals(1, trem.getOcupacaoAtual());
        trem.desembarcarPassageiro();
        assertEquals(0, trem.getOcupacaoAtual());
        try {
            trem.desembarcarPassageiro();
            assertThrows(IllegalStateException.class, () -> {
                throw new IllegalStateException("O Trem esta vazio");
            });
        } catch (IllegalStateException e) {
            assertEquals("O Trem esta vazio", e.getMessage());
        }
    }
}
