package customization;
import model.Mouse;

public class DpiDecorator extends MouseDecorator{
    private int dpiLevel;

    public DpiDecorator(Mouse decoratedMouse,int dpiLevel){
        super(decoratedMouse);
        this.dpiLevel = dpiLevel;
    }

    @Override
    public double getAdditionalPrice(){
        if (dpiLevel == 1600){
            return 10.0;
        }else if (dpiLevel == 3200){
            return 20.0;
        }else{
            return 0.0;
        }
    }

    @Override
    public String getAdditionalDescription(){
        return "with " +dpiLevel+ " DPI";
    }



}
