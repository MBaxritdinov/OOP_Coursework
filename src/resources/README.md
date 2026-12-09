# Gaming Mouse Ordering System

A Java console-based application for ordering a gaming mouse with customisations.

## Chosen product

**Gaming mouse.** The user first chooses a base model (**Wired** or **Wireless**) and then applies
customisations: sensor DPI, RGB lighting, weight and extra side buttons.

## Main features

- Choose a base mouse model (Wired or Wireless). A notification confirms the choice and the price.
- Apply customisations: sensor DPI, RGB lighting, weight and extra side buttons. Every change shows the updated price.
- Mutually exclusive customisations: each category can be chosen only once. To change it, undo it first.
- Undo the last customisation, as many times as needed.
- Payment imitation: pay by card or in cash, or cancel the order. If a payment fails, the user can try again.
- Place several orders, one after another, in one session.

## Design patterns

### Creational: Factory Method

We used the Factory Method pattern to create the base mouse models. The abstract `MouseFactory`
declares the factory method `createMouse()` and a template method `orderMouse()` that creates the mouse
and notifies the customer. Each subclass, `WiredMouseFactory` and `WirelessMouseFactory`, decides which
concrete `Mouse` to build, so `OrderingSystem` only works with `MouseFactory` and `Mouse` and never calls
a concrete constructor itself. To add a new model later, such as an ergonomic mouse, we add one `Mouse`
subclass and one factory subclass, without changing the ordering, customisation or payment code.

### Structural: Decorator

We used the Decorator pattern to add customisations to a mouse without changing its type. The abstract
`MouseDecorator` extends `Mouse` and wraps another `Mouse`; it delegates `getDescription()` and
`getPrice()` to the wrapped mouse and adds its own extra cost and description. The concrete decorators
(`DpiDecorator`, `WeightDecorator`, `LightingDecorator`, `ExtraButtonsDecorator`) supply the extra part.
This lets us combine customisations at runtime (for example
`ExtraButtonsDecorator(WeightDecorator(WiredMouse))`) instead of creating a subclass for every possible
combination, and undoing a customisation simply unwraps the last layer.

### Behavioural: Observer

We used the Observer pattern for notifications. `NotificationService` implements `Subject` and keeps a
list of `Observer`s. The factory and `Order` only depend on the `Subject` interface and call
`notifyObservers(...)` when a mouse is chosen, a customisation is applied or undone, or the order is paid
or cancelled. The concrete `ConsoleNotifier` prints the message, so a new notification channel (for
example email) can be added without changing the ordering code.

### Behavioural: Strategy

We used the Strategy pattern for the payment imitation. `PaymentService` is an interface with
`processPayment(amount)`; `CardPayment` and `CashPayment` are interchangeable implementations.
`OrderingSystem` picks one at checkout and passes it to `Order.pay(...)`, which only works with the
`PaymentService` type, so a new payment method can be added without changing `Order`.

## Git log usernames and student IDs

| GitHub username  | Full name                | Student ID |
|------------------|--------------------------|------------|
| MBaxritdinov     | Muhammadjon Baxritdinov  | 00020124   |
| muhammadamin1308 | Muhammadamin Sharifjonov | 00021829   |
| DeadMoroz01      | Azizbek Muxammadov       | 00021658   |

## Notes and assumptions

- Run `Main.java`. The app runs in the console: type the number of an option and press Enter.
- Any input that is not a listed number is rejected with a message, and the question is asked again.
- Prices are in US dollars. Payment is only simulated; no real transaction is processed.
- The application runs on a standard JDK (Java 21).
- The class diagram source is `class_diagram.drawio` in this folder (open it in draw.io).
- Git log screenshots: `git_log_21829_1.png` and `git_log_21829_2.png` in this folder.
