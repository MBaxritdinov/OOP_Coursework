package factory;
import model.Mouse;
import notification.Subject;

public abstract class MouseFactory {
    private final Subject notifier;

    protected MouseFactory(Subject notifier){
        this.notifier = notifier;
    }

    protected abstract Mouse createMouse();

    public Mouse orderMouse(){
        Mouse mouse = createMouse();
        notifier.notifyObservers(String.format("You selected the %s. Price: $%.2f",
                mouse.getName(), mouse.getPrice()));
        return mouse;
    }
}
