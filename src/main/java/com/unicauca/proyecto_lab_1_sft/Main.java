/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.unicauca.proyecto_lab_1_sft;

/**
 *
 * @author Lenovo
 */
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Create Figures
        Figure fig1 = new Circle(1.0);          // radio
        Figure fig2 = new Square(2.3);          // lado
        Figure fig3 = new Triangle(4.2, 4.5);   // base y altura

        // Load in the List
        List<Figure> figures = new ArrayList<>();
        figures.add(fig1);
        figures.add(fig2);
        figures.add(fig3);

        // Printf
        for (Figure fig : figures) {
            System.out.println(fig);
            System.out.println("Area: " + fig.calculateArea());
            System.out.println("Perimetro: " + fig.calculatePerimeter());
            System.out.println("-----------------------------------------");
        }
    }
}

