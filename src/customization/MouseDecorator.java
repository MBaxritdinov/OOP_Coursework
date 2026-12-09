package customization;

import model.Mouse;
import model.MouseType;

public abstract class MouseDecorator extends Mouse{
    protected Mouse decoratedMouse;

    public MouseDecorator(Mouse decoratedMouse){
        super(decoratedMouse.getName(), decoratedMouse.getDescription(), decoratedMouse.getBasePrice(), decoratedMouse.getType());
        this.decoratedMouse = decoratedMouse;
    }

    public abstract double getAdditionalPrice();

    public abstract String getAdditionalDescription();


    public Mouse getDecoratedMouse(){
        return decoratedMouse;
    }

    @Override
    public String getName(){
        return decoratedMouse.getName();
    }

    @Override
    public double getBasePrice(){
        return decoratedMouse.getBasePrice();
    }

    @Override
    public MouseType getType(){
        return decoratedMouse.getType();
    }

    @Override
    public String getDescription(){
        return decoratedMouse.getDescription() + ", " + getAdditionalDescription();
    }

    @Override
    public double getPrice(){
        return decoratedMouse.getPrice() + getAdditionalPrice();
    }


}
