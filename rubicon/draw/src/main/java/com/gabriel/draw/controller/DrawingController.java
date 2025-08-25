package com.gabriel.draw.controller;

import com.gabriel.draw.model.Line;
import com.gabriel.draw.model.Rectangle;
import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController  implements MouseListener, MouseMotionListener {
    private Point mouseUp;
    final private DrawingView drawingView;

    Shape shapeCurrent;
    AppService appService;
     public DrawingController(AppService appService, DrawingView drawingView){
       this.appService = appService;
         this.drawingView = drawingView;
         drawingView.addMouseListener(this);
         drawingView.addMouseMotionListener(this);
         appService.setDrawMode(DrawMode.Idle);
         if (appService.getShapeMode() == null) {
             appService.setShapeMode(ShapeMode.Line);
         }
     }
    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mousePressed(MouseEvent e) {
        if(appService.getDrawMode() == DrawMode.Idle) {
            Point start = e.getPoint();
            if (appService.getShapeMode() == ShapeMode.Line) {
                shapeCurrent = new Line(start, start);
            } else if (appService.getShapeMode() == ShapeMode.Rectangle) {
                shapeCurrent = new com.gabriel.draw.model.Rectangle(start, start);
            } else if (appService.getShapeMode() == ShapeMode.Ellipse) {
                shapeCurrent = new com.gabriel.draw.model.Ellipse(start, start);
            }
            if (shapeCurrent != null) {
                shapeCurrent.getRendererService().render(drawingView.getGraphics(), shapeCurrent, false);
                appService.setDrawMode(DrawMode.MousePressed);
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
         if(appService.getDrawMode() == DrawMode.MousePressed){
             mouseUp = e.getPoint();
             appService.scale(shapeCurrent,mouseUp);
             shapeCurrent.getRendererService().render(drawingView.getGraphics(), shapeCurrent,true );
             appService.create(shapeCurrent);
             appService.setDrawMode(DrawMode.Idle);
             drawingView.repaint();
         }
    }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }

    @Override
    public void mouseDragged(MouseEvent e) {
        if(appService.getDrawMode() == DrawMode.MousePressed) {
            mouseUp = e.getPoint();
            shapeCurrent.getRendererService().render(drawingView.getGraphics(), shapeCurrent,true );
            appService.scale(shapeCurrent,mouseUp);
            shapeCurrent.getRendererService().render(drawingView.getGraphics(), shapeCurrent,true );
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) { }
}
