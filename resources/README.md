# Gaming Mouse Ordering System

A Java console-based application for ordering a gaming mouse with customisations.

## Chosen Product

**Gaming mouse.** The user first chooses a base model (**Wired** or **Wireless**) and then applies
customisations: DPI level, weight, RGB lighting and extra programmable buttons.

## Main Features

- Choose a base mouse model (Wired or Wireless).
- Apply customisations: DPI level, weight, RGB lighting, extra buttons.
- Receive a notification after every action (model chosen, customisation applied, order placed, etc.).
- Undo the last customisation.
- Mutually exclusive customisations: DPI and weight can each be selected only once (choosing a new one replaces the previous).
- Stackable customisations: RGB lighting and extra buttons can be combined freely.
- Payment imitation: pay by card or by cash.
- Place or cancel the order.

## Design Patterns

### Creational: Factory Method

We used the Factory Method pattern to create the base mouse models. The abstract `MouseFactory`
declares `createMouse(MouseType)`, and its subclass `GamingMouseFactory` decides whether to build a
`WiredMouse` or a `WirelessMouse`, so `OrderingSystem` only ever receives a `Mouse` and never calls a
concrete constructor itself. This keeps object creation in one place: to add a new model later, such as
an ergonomic or a left-handed mouse, we only add a new `Mouse` subclass, a new `MouseType` value and one
case in the factory, without touching the ordering, customisation or payment code.

### Structural: Decorator

We used the Decorator pattern to add customisations to a mouse without changing its type. The abstract
`MouseDecorator` extends `Mouse` and wraps another `Mouse`; it delegates `getDescription()` and
`getPrice()` to the wrapped mouse and adds its own extra cost and description. The concrete decorators
(`DpiDecorator`, `WeightDecorator`, `LightingDecorator`, `ExtraButtonsDecorator`) supply the extra part.
This lets us combine any number of customisations dynamically (for example
`ExtraButtonsDecorator(WeightDecorator(WiredMouse))`) instead of creating a subclass for every possible
combination of options.

### Behavioural: Observer

We used the Observer pattern for notifications. `NotificationService` implements `Subject` and keeps a
list of `Observer`s; after every significant action the `Order` calls `notifyObservers(...)`, which calls
`update(...)` on each registered observer. The concrete `ConsoleNotifier` prints the message to the
console. The core logic only depends on the abstract `Subject`/`Observer` types, so a new notification
channel (for example email) can be added without changing the order logic.

### Behavioural: Strategy

We used the Strategy pattern for the payment imitation. `PaymentStrategy` is an interface with a
`pay(amount)` method; `CardPayment` and `CashPayment` are interchangeable implementations. `Order` holds
a `PaymentStrategy` and delegates to it, so the payment method can be chosen and swapped at runtime.

## Git Log Usernames and Student IDs

| GitHub username  | Full name               | Student ID |
|------------------|-------------------------|------------|
| MBaxritdinov     | Muhammadjon Baxritdinov | 00020124   |
| muhammadamin1308 | Muhammadamin Sharifjonov| 00021829   |
| DeadMoroz01      | Azizbek Muxammadov      | 00021658   |

## Additional Notes and Assumptions

- Payment is simulated; no real transaction is processed.
- Prices are illustrative and are stored in the concrete mouse and decorator classes.
- The application is console-based and runs on a standard JDK (Java 21).
