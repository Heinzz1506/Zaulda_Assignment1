package com.gabriel.draw.service;

import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;
import java.awt.geom.Line2D;

public class LineRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line ln = (Line) shape;
        Graphics2D g2 = (Graphics2D) g;
        if (xor) {
            g2.setXORMode(ln.getColor());
        } else {
            g2.setPaintMode();
            g2.setColor(ln.getColor());
        }
        Line2D.Double line2d = new Line2D.Double(
                ln.getLocation().x, ln.getLocation().y,
                ln.getEnd().x, ln.getEnd().y
        );
        g2.draw(line2d);
    }
}
