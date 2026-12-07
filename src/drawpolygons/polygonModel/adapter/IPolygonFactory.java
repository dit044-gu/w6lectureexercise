package drawpolygons.polygonModel.adapter;

public interface IPolygonFactory {
    Polygon createRectangle(int x, int y);

    Polygon createTriangle(int x, int y);

    Polygon createSquare(int x, int y);
}
