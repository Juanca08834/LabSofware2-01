/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unicauca.proyecto_lab_1_sft;

/**
 *
 * @author Lenovo
 */
public class Square extends Figure {
    private double side;

    public Square(double side) {
        setSide(side);
    }

    public double getSide() {
        return side;
    }

    public final void setSide(double side) {
        if (side <= 0) throw new IllegalArgumentException("Side must be > 0");
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return "Square  -  Lado : " + side + " ";
    }
}