/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unicauca.proyecto_lab_1_sft;

/**
 *
 * @author Lenovo
 */

public class Triangle extends Figure {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        setBase(base);
        setHeight(height);
    }

    public double getBase() {
        return base;
    }

    public final void setBase(double base) {
        if (base <= 0) throw new IllegalArgumentException("Base must be > 0");
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public final void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("Height must be > 0");
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return (base * height) / 2.0;
    }

    @Override
    public double calculatePerimeter() {
        double hyp = Math.sqrt(base * base + height * height);
        return base + height + hyp;
    }

    @Override
    public String toString() {
        return "Triangle  -  base : " + base + "  -  Altura : " + height + " ";
    }
}