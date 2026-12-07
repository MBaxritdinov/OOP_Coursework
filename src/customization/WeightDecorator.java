package customization;
import model.Mouse;

public class WeightDecorator extends MouseDecorator{
    private String weightType;

    public WeightDecorator(Mouse decoratedMouse, String weightType){
        super(decoratedMouse);
        this.weightType = weightType;
    }

    @Override
    public double getAdditionalPrice() {
        if (weightType.equals("Light")){
            return 5.0;
        } else if (weightType.equals("Heavy")) {
            return 8.0;
        }else{
            return 0.0;
        }
    }

    @Override
    public String getAdditionalDescription() {
        return "with " + weightType.toLowerCase() + " weight";
    }
}
