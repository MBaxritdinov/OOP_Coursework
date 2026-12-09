package factory;
import model.Mouse;
import model.MouseType;
import model.WiredMouse;
import model.WirelessMouse;
import notification.Subject;

public class GamingMouseFactory extends MouseFactory{
    public GamingMouseFactory(Subject notifier){
        super(notifier);
    }

    @Override
    public Mouse createMouse(MouseType type){
        return switch (type){
            case WIRED -> new WiredMouse();
            case WIRELESS -> new WirelessMouse();
        };
    }
}
