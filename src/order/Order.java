package order;

import customization.MouseDecorator;
import model.Mouse;
import model.OrderStatus;
import notification.Subject;
import payment.PaymentService;

import java.util.ArrayDeque;
import java.util.Deque;

public class Order {
    private Mouse mouse;
    private final Deque<MouseDecorator> customisations = new ArrayDeque<>();
    private OrderStatus status = OrderStatus.NEW;
    private final Subject notifier;

    public Order(Mouse mouse, Subject notifier){
        this.mouse = mouse;
        this.notifier = notifier;
    }

    public boolean hasCustomisation(Class<? extends MouseDecorator> type){
        for (MouseDecorator customisation : customisations){
            if (type.isInstance(customisation)){
                return true;
            }
        }
        return false;
    }

    public boolean addCustomisation(MouseDecorator customisation){
        if (hasCustomisation(customisation.getClass())){
            notifier.notifyObservers("You have already chosen this option. Undo it first if you want to change it.");
            return false;
        }
        customisations.push(customisation);
        mouse = customisation;
        status = OrderStatus.IN_PROGRESS;
        notifier.notifyObservers(String.format("Added: %s. New price: $%.2f",
                customisation.getAdditionalDescription(), getTotalPrice()));
        return true;
    }

    public void undoLastCustomisation(){
        if (customisations.isEmpty()){
            notifier.notifyObservers("There is nothing to undo.");
            return;
        }
        MouseDecorator removed = customisations.pop();
        mouse = removed.getDecoratedMouse();
        notifier.notifyObservers(String.format("Removed: %s. New price: $%.2f",
                removed.getAdditionalDescription(), getTotalPrice()));
    }

    public boolean pay(PaymentService paymentMethod){
        if (status == OrderStatus.PLACED || status == OrderStatus.CANCELLED){
            notifier.notifyObservers("This order is already closed.");
            return false;
        }
        if (!paymentMethod.processPayment(getTotalPrice())){
            notifier.notifyObservers("Payment failed. Please try another payment method.");
            return false;
        }
        status = OrderStatus.PLACED;
        notifier.notifyObservers("Thank you! Your order has been placed and paid by "
                + paymentMethod.getMethodName().toLowerCase() + ".");
        return true;
    }

    public void cancel(){
        status = OrderStatus.CANCELLED;
        notifier.notifyObservers("Your order has been cancelled.");
    }

    public double getTotalPrice(){
        return mouse.getPrice();
    }

    public String getSummary(){
        return String.format("%s: %s | Total: $%.2f", mouse.getName(), mouse.getDescription(), getTotalPrice());
    }

    public Mouse getCurrentMouse(){
        return mouse;
    }

    public OrderStatus getStatus(){
        return status;
    }
}
