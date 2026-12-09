package drawpolygons.view2d;

import drawpolygons.polygonModel.adapter.IPolygonFactory;
import drawpolygons.polygonModel.adapter.Polygon;
import drawpolygons.polygonModel.adapter.PolygonFactory;

public class DrawablePolygonFactory implements IPolygonFactory {
    @Override
    public Polygon createRectangle(int x, int y) {
        Polygon rect = PolygonFactory.getTheFactory().createRectangle(x,y);
        return new DrawablePolygon(rect);
    }

    @Override
    public Polygon createTriangle(int x, int y) {
        Polygon tri = PolygonFactory.getTheFactory().createTriangle(x,y);
        return new DrawablePolygon(tri);
    }

    @Override
    public Polygon createSquare(int x, int y) {
        Polygon squ = PolygonFactory.getTheFactory().createSquare(x,y);
        return new DrawablePolygon(squ);
    }
}
