package factory;
import model.Mouse;
import model.MouseType;
import model.WiredMouse;
import model.WirelessMouse;

public class GamingMouseFactory extends MouseFactory{
    @Override
    public Mouse createMouse(MouseType type){
        return switch (type){
            case WIRED -> new WiredMouse();
            case WIRELESS -> new WirelessMouse();
        };
    }
}

