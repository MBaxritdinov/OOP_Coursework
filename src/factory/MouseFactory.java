package factory;
import model.Mouse;
import model.MouseType;

public abstract class MouseFactory {
    public abstract Mouse createMouse(MouseType type);

    public Mouse orderMouse(MouseType type){
        return createMouse(type);
    }
}
