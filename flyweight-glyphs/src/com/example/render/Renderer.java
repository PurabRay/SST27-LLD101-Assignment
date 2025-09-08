package com.example.render;
import java.util.Objects;
public class Renderer {
    private final TextStyleFactory factory;
    public Renderer(TextStyleFactory factory) {
        this.factory = Objects.requireNonNull(factory, "factory");
    }
    public int render(String text) {
        int cost = 0;
        for (char c : text.toCharArray()) {
            TextStyle style = factory.getTextStyle("Inter", 14, (c % 7 == 0));
            Glyph g = new Glyph(c, style);
            cost += g.drawCost();
        }
        return cost;
    }
}