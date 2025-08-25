package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class EllipseRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Ellipse el = (Ellipse) shape;
        Point s = el.getLocation();
        Point e = el.getEnd();
        double x = Math.min(s.x, e.x);
        double y = Math.min(s.y, e.y);
        double w = Math.abs(e.x - s.x);
        double h = Math.abs(e.y - s.y);

        Graphics2D g2 = (Graphics2D) g;
        if (xor) {
            g2.setXORMode(el.getColor());
        } else {
            g2.setPaintMode();
            g2.setColor(el.getColor());
        }
        Ellipse2D.Double ellipse = new Ellipse2D.Double(x, y, w, h);
        g2.draw(ellipse);
    }
}
