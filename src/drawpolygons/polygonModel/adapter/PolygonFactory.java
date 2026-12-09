package drawpolygons.polygonModel.adapter;

import drawpolygons.polygonModel.shapes.*;

public class PolygonFactory implements IPolygonFactory {
    private static PolygonFactory theFactory;

    public static PolygonFactory getTheFactory() {
        if(theFactory == null)
            theFactory = new PolygonFactory();
        return theFactory;
    }

    private PolygonFactory() {}

    @Override
    public Polygon createRectangle(int x, int y) {
        return new PolygonWrapper(new Rectangle(x,y,4,2));
    }
    @Override
    public Polygon createTriangle(int x, int y) { return new PolygonWrapper(new Triangle(x,y,2,2)); }
    @Override
    public Polygon createSquare(int x, int y) { return new PolygonWrapper(new Rectangle(x,y,2,2)); }
}

// Exercise until 16:40 :)