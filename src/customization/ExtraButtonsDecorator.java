package customization;
import model.Mouse;

public class ExtraButtonsDecorator extends MouseDecorator {
    private int buttonCount;

    public ExtraButtonsDecorator(Mouse decoratedMouse, int buttonCount){
        super(decoratedMouse);
        this.buttonCount = buttonCount;
    }


    @Override
    public double getAdditionalPrice() {
        return buttonCount * 5.99;
    }

    @Override
    public String getAdditionalDescription() {
        return "with " + buttonCount + " extra buttons";
    }
}
