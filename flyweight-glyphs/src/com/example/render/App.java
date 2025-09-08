package com.example.render;
public class App {
    public static void main(String[] args) {
        Renderer r = new Renderer(new TextStyleFactory());
        System.out.println("Cost=" + r.render("Hello Flyweight! ".repeat(2000)));
        TextStyleFactory factory = new TextStyleFactory();
        TextStyle style1 = factory.getTextStyle("Inter", 14, true);
        TextStyle style2 = factory.getTextStyle("Inter", 14, true);
        System.out.println("Same instance: " + (style1 == style2));
    }
}