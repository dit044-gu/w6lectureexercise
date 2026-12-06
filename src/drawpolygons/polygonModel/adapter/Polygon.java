package drawpolygons.polygonModel.adapter;

import java.awt.*;

public interface Polygon {
    void paint(Graphics g);
    void updateCenter(int newX, int newY);
    int getCenterX();
    int getCenterY();
}
