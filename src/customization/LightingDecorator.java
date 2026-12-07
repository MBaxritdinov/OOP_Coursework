package customization;
import model.Mouse;
public class LightingDecorator extends MouseDecorator {
    private boolean hasRGB;

    public LightingDecorator(Mouse decoratedMouse,boolean hasRGB){
        super(decoratedMouse);
        this.hasRGB = hasRGB;
    }


    @Override
    public double getAdditionalPrice() {
        if (hasRGB){
            return 15.0;
        }else {
            return 0.0;
        }
    }

    @Override
    public String getAdditionalDescription() {
        if (hasRGB){
            return "with RGB lighting";
        }else {
            return "without RGB lighting";
        }
    }
}
