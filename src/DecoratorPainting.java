import java.util.ArrayList;
import java.util.List;

/*
  Abstraction to represent a (possibly) decorated painting
 */
interface IPainting {
    List<String> getPaintType();
}

class BasePainting implements IPainting {
    // we'd also want to add components
    public List<String> getPaintType() {
        return new ArrayList<>();
    }
}

// This represents another painting with a banana drawn onto it
class PaintingWithBanana2 implements IPainting {
    private IPainting basePainting; // the painting onto which the banana decoration was added

    public PaintingWithBanana2(IPainting basePainting) {
        this.basePainting = basePainting;
    }

    @Override
    public List<String> getPaintType() {
        List<String> paints = basePainting.getPaintType();
        paints.add("Acrylic");
        return paints;
    }
}

// This represents another painting with a banana drawn onto it
class PaintingWithPineapple2 implements IPainting {
    private IPainting basePainting; // the painting onto which the banana decoration was added

    public PaintingWithPineapple2(IPainting basePainting) {
        this.basePainting = basePainting;
    }

    @Override
    public List<String> getPaintType() {
        List<String> paints = basePainting.getPaintType();
        paints.add("Oil");
        return paints;
    }
}

public class DecoratorPainting {
    static void main() {
        // Empty painting:
        IPainting empty = new BasePainting();

        // Painting with banana;
        IPainting withBanana = new PaintingWithBanana2(new BasePainting());

        // Painting with banana and pineapple;
        IPainting withBoth = new PaintingWithPineapple2(new PaintingWithBanana2(new BasePainting()));
    }
}
