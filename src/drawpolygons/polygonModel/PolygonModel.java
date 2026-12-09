package drawpolygons.polygonModel;

import drawpolygons.polygonModel.adapter.IPolygonFactory;
import drawpolygons.polygonModel.adapter.Polygon;
import drawpolygons.polygonModel.adapter.PolygonFactory;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Iterator;

// Implementing the Iterable<Polygon> interface here makes it possible
// to write for loops directly over the model, as if it were a list
public class PolygonModel implements Iterable<Polygon> {
    private ArrayList<Polygon> polygons;
    private boolean direction = true;
    private int ticker = 0;
    private IPolygonFactory factory; // bridge :)

    public PolygonModel(IPolygonFactory factory) {
        this.factory = factory;
        polygons = new ArrayList<>(10);
        // Should the initial three polygons really be hard-coded in the constructor like this?
        polygons.add(factory.createSquare(50,50));
        polygons.add(factory.createTriangle(100,100));
        polygons.add(factory.createRectangle(50,150));
    }

    @Override
    public Iterator<Polygon> iterator() {
        return polygons.iterator();
    }

    public void update() {
        ticker++;
        int value = direction ? 10 : -10;
        for (Polygon p: polygons) {
            p.updateCenter(p.getCenterX()+value, p.getCenterY()+value);
        }
        if (ticker > 10) {
            direction = !direction;
            ticker = 0;
        }
    }

    public void addPolygon(int x, int y) {
        polygons.add(factory.createSquare(x,y));
    }
}
