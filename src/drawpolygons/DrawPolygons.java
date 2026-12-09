package drawpolygons;

import drawpolygons.controller.PolygonMouseController;
import drawpolygons.polygonModel.PolygonModel;
import drawpolygons.polygonModel.adapter.*;
import drawpolygons.view2d.DrawablePolygonFactory;
import drawpolygons.view2d.PolygonView;

import javax.swing.*;
import java.util.*;
import javax.swing.Timer;

public class DrawPolygons extends JComponent {
    static void main() {
        JFrame frame = new JFrame();
        PolygonModel model = new PolygonModel(new DrawablePolygonFactory());
        PolygonView view = new PolygonView(model);
        PolygonMouseController controller = new PolygonMouseController(model, view);
        view.addMouseListener(controller);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setBounds(30,30,300,300);
        frame.getContentPane().add(view);
        frame.setVisible(true);

        /*
           Does the clock really belong in the application?
           Moving it to the model might be better.
         */
        Timer timer = new Timer(500, e -> {
            model.update();
            view.repaint();});
        timer.start();
    }


}