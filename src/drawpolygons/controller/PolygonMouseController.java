package drawpolygons.controller;

import drawpolygons.polygonModel.PolygonModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class PolygonMouseController implements MouseListener {
    private PolygonModel model;
    /*
      Note: we could have written PolygonView instead of its superclass Component,
            but since we only need repaint() we might as well follow DIP
     */
    private Component view;

    public PolygonMouseController(PolygonModel model, Component view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        model.addPolygon(e.getX(),e.getY());
        view.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }
    @Override
    public void mouseReleased(MouseEvent e) {
    }
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}
