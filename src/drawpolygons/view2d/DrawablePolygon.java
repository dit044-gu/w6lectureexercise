package drawpolygons.view2d;

import drawpolygons.polygonModel.adapter.Polygon;

import java.awt.*;
import java.util.List;

public class DrawablePolygon implements Polygon { // Decorator :)
    private Polygon wrappedPolygon;

    public DrawablePolygon(Polygon wrappedPolygon) {
        this.wrappedPolygon = wrappedPolygon;
    }

    public void paint(Graphics g) {
        List<Point> corners = getCorners();
        // first and last point should be the same
        corners.add(corners.get(0));
        Point from = null;
        for (Point to : corners) {
            if (from != null) {
                g.drawLine(from.x, from.y, to.x, to.y);
            }
            from = to;
        }
    }
    @Override
    public void updateCenter(int newX, int newY) {
        wrappedPolygon.updateCenter(newX, newY);
    }

    @Override
    public int getCenterX() {
        return wrappedPolygon.getCenterX();
    }

    @Override
    public int getCenterY() {
        return wrappedPolygon.getCenterY();
    }

    @Override
    public List<Point> getCorners() {
        return wrappedPolygon.getCorners();
    }
}
