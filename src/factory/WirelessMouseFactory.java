package factory;
import model.Mouse;
import model.WirelessMouse;
import notification.Subject;

public class WirelessMouseFactory extends MouseFactory{
    public WirelessMouseFactory(Subject notifier){
        super(notifier);
    }

    @Override
    protected Mouse createMouse(){
        return new WirelessMouse();
    }
}
