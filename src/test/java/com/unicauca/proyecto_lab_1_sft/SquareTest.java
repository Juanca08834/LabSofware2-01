package com.unicauca.proyecto_lab_1_sft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SquareTest {

    @Test
    void testArea() {
        Square s = new Square(2.0);
        assertEquals(4.0, s.calculateArea(), 0.0001);
    }

    @Test
    void testPerimeter() {
        Square s = new Square(2.0);
        assertEquals(8.0, s.calculatePerimeter(), 0.0001);
    }
}
