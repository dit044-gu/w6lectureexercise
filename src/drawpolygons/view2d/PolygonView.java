package drawpolygons.view2d;

import drawpolygons.polygonModel.PolygonModel;
import drawpolygons.polygonModel.adapter.Polygon;

import javax.swing.*;
import java.awt.*;

public class PolygonView extends JComponent {
    private PolygonModel model;
    private JFrame frame;

    public PolygonView(PolygonModel model) {
        this.model = model;
    }

    @Override
    public void paint(Graphics g) {
        for (Polygon currentPolygon : model) {
            ((DrawablePolygon)currentPolygon).paint(g);
        }
    }
}