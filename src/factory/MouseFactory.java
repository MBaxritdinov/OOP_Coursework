package factory;
import model.Mouse;
import model.MouseType;
import notification.Subject;

public abstract class MouseFactory {
    private final Subject notifier;

    protected MouseFactory(Subject notifier){
        this.notifier = notifier;
    }

    public abstract Mouse createMouse(MouseType type);

    public Mouse orderMouse(MouseType type){
        Mouse mouse = createMouse(type);
        notifier.notifyObservers(String.format("You selected the %s. Price: $%.2f",
                mouse.getName(), mouse.getPrice()));
        return mouse;
    }
}
