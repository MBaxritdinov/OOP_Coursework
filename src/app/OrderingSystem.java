package app;

import customization.DpiDecorator;
import customization.ExtraButtonsDecorator;
import customization.LightingDecorator;
import customization.MouseDecorator;
import customization.WeightDecorator;
import factory.MouseFactory;
import factory.WiredMouseFactory;
import factory.WirelessMouseFactory;
import model.Mouse;
import notification.ConsoleNotifier;
import notification.NotificationService;
import order.Order;
import payment.CardPayment;
import payment.CashPayment;
import payment.PaymentService;

import java.util.Scanner;

public class OrderingSystem {
    private final NotificationService notifier = new NotificationService();
    private final Scanner scanner = new Scanner(System.in);
    private Order order;

    public OrderingSystem(){
        notifier.registerObserver(new ConsoleNotifier());
    }

    public void run(){
        System.out.println("=== Welcome to the Gaming Mouse Shop ===");
        boolean orderAnother = true;
        while (orderAnother){
            Mouse mouse = chooseFactory().orderMouse();
            order = new Order(mouse, notifier);
            customise();
            checkout();
            System.out.println("\nWould you like to place another order?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            orderAnother = readChoice(1, 2) == 1;
        }
        System.out.println("Thank you for shopping with us. Goodbye!");
    }

    private MouseFactory chooseFactory(){
        System.out.println("\nPlease choose a mouse:");
        System.out.println("1. Wired Mouse    ($49.99)");
        System.out.println("2. Wireless Mouse ($79.99)");
        if (readChoice(1, 2) == 1){
            return new WiredMouseFactory(notifier);
        }
        return new WirelessMouseFactory(notifier);
    }

    private void customise(){
        while (true){
            System.out.println("\nYour mouse: " + order.getSummary());
            System.out.println("What would you like to do?");
            System.out.println("1. Choose sensor DPI");
            System.out.println("2. Choose lighting");
            System.out.println("3. Choose weight");
            System.out.println("4. Add extra side buttons");
            System.out.println("5. Undo last customisation");
            System.out.println("6. Go to checkout");
            switch (readChoice(1, 6)){
                case 1 -> chooseDpi();
                case 2 -> chooseLighting();
                case 3 -> chooseWeight();
                case 4 -> chooseButtons();
                case 5 -> order.undoLastCustomisation();
                default -> { return; }
            }
        }
    }

    private boolean alreadyChosen(Class<? extends MouseDecorator> type){
        if (order.hasCustomisation(type)){
            System.out.println("You have already chosen this option. Undo it first if you want to change it.");
            return true;
        }
        return false;
    }

    private void chooseDpi(){
        if (alreadyChosen(DpiDecorator.class)) return;
        System.out.println("\nChoose sensor DPI:");
        System.out.println("1. 800 DPI  (included)");
        System.out.println("2. 1600 DPI (+$10.00)");
        System.out.println("3. 3200 DPI (+$20.00)");
        System.out.println("4. Back");
        int choice = readChoice(1, 4);
        if (choice == 4) return;
        int dpi = choice == 1 ? 800 : choice == 2 ? 1600 : 3200;
        order.addCustomisation(new DpiDecorator(order.getCurrentMouse(), dpi));
    }

    private void chooseLighting(){
        if (alreadyChosen(LightingDecorator.class)) return;
        System.out.println("\nChoose lighting:");
        System.out.println("1. RGB lighting (+$15.00)");
        System.out.println("2. No lighting  (included)");
        System.out.println("3. Back");
        int choice = readChoice(1, 3);
        if (choice == 3) return;
        order.addCustomisation(new LightingDecorator(order.getCurrentMouse(), choice == 1));
    }

    private void chooseWeight(){
        if (alreadyChosen(WeightDecorator.class)) return;
        System.out.println("\nChoose weight:");
        System.out.println("1. Standard (included)");
        System.out.println("2. Light    (+$5.00)");
        System.out.println("3. Heavy    (+$8.00)");
        System.out.println("4. Back");
        int choice = readChoice(1, 4);
        if (choice == 4) return;
        String weight = choice == 1 ? "Standard" : choice == 2 ? "Light" : "Heavy";
        order.addCustomisation(new WeightDecorator(order.getCurrentMouse(), weight));
    }

    private void chooseButtons(){
        if (alreadyChosen(ExtraButtonsDecorator.class)) return;
        System.out.println("\nChoose extra side buttons:");
        System.out.println("1. 2 buttons (+$11.98)");
        System.out.println("2. 4 buttons (+$23.96)");
        System.out.println("3. Back");
        int choice = readChoice(1, 3);
        if (choice == 3) return;
        order.addCustomisation(new ExtraButtonsDecorator(order.getCurrentMouse(), choice == 1 ? 2 : 4));
    }

    private void checkout(){
        System.out.println("\n--- Checkout ---");
        System.out.println(order.getSummary());
        System.out.println("1. Pay by card");
        System.out.println("2. Pay in cash");
        System.out.println("3. Cancel the order");
        int choice = readChoice(1, 3);
        if (choice == 3){
            order.cancel();
            return;
        }
        PaymentService paymentMethod = choice == 1 ? new CardPayment() : new CashPayment();
        order.pay(paymentMethod);
    }

    private int readChoice(int min, int max){
        while (true){
            System.out.print("> ");
            if (!scanner.hasNextLine()){
                System.out.println("\nNo more input. Goodbye!");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= min && choice <= max){
                    return choice;
                }
            } catch (NumberFormatException ignored){
                // handled by the message below
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
