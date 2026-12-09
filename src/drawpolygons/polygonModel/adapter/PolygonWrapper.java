package drawpolygons.polygonModel.adapter;

import java.awt.*;
import java.util.List;

/**
 * The purpose of this class is to present an object of type
 *     DIT953.polygonModel.shapes.Polygon
 * into an object of type
 *     DIT953.polygonModel.adapter.Polygon
 */
/* package-private */ class PolygonWrapper implements Polygon {
    private final drawpolygons.polygonModel.shapes.Polygon wrappedPolygon;

    PolygonWrapper(drawpolygons.polygonModel.shapes.Polygon toBeWrapped) {
        this.wrappedPolygon = toBeWrapped;
    }

    /* This is where the magic happens */
    @Override
    public void updateCenter(int newX, int newY) {
        Point oldCenter = wrappedPolygon.getCenterPoint();
        wrappedPolygon.translate(newX - oldCenter.x, newY - oldCenter.y);
    }

    @Override
    public int getCenterX() {
        return wrappedPolygon.getCenterPoint().x;
    }

    @Override
    public int getCenterY() {
        return wrappedPolygon.getCenterPoint().y;
    }

    @Override
    public List<Point> getCorners() {
        return wrappedPolygon.getCorners();
    }
}
