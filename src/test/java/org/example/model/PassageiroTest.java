package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PassageiroTest {
    @Test
    void testTemDesconto() {
        Passageiro p1 = new Passageiro("Joao", 10, "123456789");
        Passageiro p2 = new Passageiro("Maria", 25, "123456789");
        Passageiro p3 = new Passageiro("Ana", 65, "123456789");
        assertTrue(p1.temDesconto()); // Tem que retornar true
        assertFalse(p2.temDesconto()); // Tem que retornar false
        assertTrue(p3.temDesconto()); // Tem que retornar true
    }
}
