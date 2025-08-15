package com.unicauca.proyecto_lab_1_sft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {

    @Test
    void testArea() {
        Triangle t = new Triangle(3.0, 4.0);
        assertEquals(6.0, t.calculateArea(), 0.0001);
    }

    @Test
    void testPerimeter() {
        Triangle t = new Triangle(3.0, 4.0);
        double expected = 3.0 + 4.0 + 5.0; // Hipotenusa = 5
        assertEquals(expected, t.calculatePerimeter(), 0.0001);
    }
}
