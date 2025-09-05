package com.gabriel.draw.component;

import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class DrawingMenuBar extends JMenuBar implements ActionListener {
    private final AppService appService;

    private final JMenuItem lineMenuItem = new JMenuItem("Line");
    private final JMenuItem rectangleMenuItem = new JMenuItem("Rectangle");
    private final JMenuItem ellipseMenuItem = new JMenuItem("Ellipse");

    private final JMenuItem undoMenuItem = new JMenuItem("Undo");
    private final JMenuItem redoMenuItem = new JMenuItem("Redo");

    private final JMenuItem colorMenuItem = new JMenuItem("Color");

    public DrawingMenuBar(AppService appService) {
        super();
        this.appService = appService;

        // --- Edit menu ---
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);
        add(editMenu);

        undoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
        undoMenuItem.addActionListener(this);
        editMenu.add(undoMenuItem);

        redoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        redoMenuItem.addActionListener(this);
        editMenu.add(redoMenuItem);

        // --- Draw menu ---
        JMenu drawMenu = new JMenu("Draw");
        drawMenu.setMnemonic(KeyEvent.VK_D);
        add(drawMenu);

        drawMenu.add(lineMenuItem);
        lineMenuItem.addActionListener(this);

        drawMenu.add(rectangleMenuItem);
        rectangleMenuItem.addActionListener(this);

        drawMenu.add(ellipseMenuItem);
        ellipseMenuItem.addActionListener(this);

        // --- Properties menu ---
        JMenu propertiesMenu = new JMenu("Properties");
        propertiesMenu.setMnemonic(KeyEvent.VK_P);
        add(propertiesMenu);

        // Add Color option
        colorMenuItem.addActionListener(this);
        propertiesMenu.add(colorMenuItem);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == undoMenuItem) {
            appService.undo();
        } else if (e.getSource() == redoMenuItem) {
            appService.redo();
        } else if (e.getSource() == lineMenuItem) {
            appService.setShapeMode(ShapeMode.Line);
        } else if (e.getSource() == rectangleMenuItem) {
            appService.setShapeMode(ShapeMode.Rectangle);
        } else if (e.getSource() == ellipseMenuItem) {
            appService.setShapeMode(ShapeMode.Ellipse);
        } else if (e.getSource() == colorMenuItem) {
            Color chosenColor = JColorChooser.showDialog(this, "Choose Drawing Color", Color.BLACK);
            if (chosenColor != null) {
                appService.setColor(chosenColor);
            }
        }
    }
}
