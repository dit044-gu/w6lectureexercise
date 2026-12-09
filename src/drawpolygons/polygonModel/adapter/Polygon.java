package drawpolygons.polygonModel.adapter;

import java.awt.*;
import java.util.List;

public interface Polygon {
    void updateCenter(int newX, int newY);
    int getCenterX();
    int getCenterY();
    List<Point> getCorners();
}
