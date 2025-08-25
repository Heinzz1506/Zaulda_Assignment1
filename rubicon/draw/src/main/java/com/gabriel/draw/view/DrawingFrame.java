package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingFrame extends JFrame {

    public DrawingFrame(AppService appService){
        super("Rubicon Drawing (v2)");
        setLayout(new BorderLayout());

        var winCtl = new DrawingWindowController(appService);
        addWindowListener(winCtl);
        addWindowFocusListener(winCtl);
        addWindowStateListener(winCtl);

        // Toolbar version 2: use JToolBar
        JToolBar tools = new JToolBar();
        tools.setFloatable(false);

        ButtonGroup bg = new ButtonGroup();
        JToggleButton bLine = new JToggleButton("Ln");
        JToggleButton bRect = new JToggleButton("Rect");
        JToggleButton bEllipse = new JToggleButton("Elps");
        bg.add(bLine); bg.add(bRect); bg.add(bEllipse);
        bLine.setSelected(true);
        appService.setShapeMode(ShapeMode.Line);

        bLine.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        bRect.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        bEllipse.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        tools.add(new JLabel("Mode "));
        tools.add(bLine);
        tools.add(bRect);
        tools.add(bEllipse);

        add(tools, BorderLayout.NORTH);

        DrawingView drawingView = new DrawingView(appService);
        add(drawingView, BorderLayout.CENTER);
    }
}
