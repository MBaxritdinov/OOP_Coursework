package factory;
import model.Mouse;
import model.WiredMouse;
import notification.Subject;

public class WiredMouseFactory extends MouseFactory{
    public WiredMouseFactory(Subject notifier){
        super(notifier);
    }

    @Override
    protected Mouse createMouse(){
        return new WiredMouse();
    }
}
