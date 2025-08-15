package com.unicauca.proyecto_lab_1_sft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    @Test
    void testArea() {
        Circle c = new Circle(1.0);
        assertEquals(Math.PI, c.calculateArea(), 0.0001);
    }

    @Test
    void testPerimeter() {
        Circle c = new Circle(1.0);
        assertEquals(2 * Math.PI, c.calculatePerimeter(), 0.0001);
    }
}
