# Group Contribution Report

## Group information

- Group No/Name: _to be filled_
- Group members' IDs: 00020124, 00021658, 00021829
- Technology used for group collaboration/communication: _to be filled_

## Contributions

### Student ID: 21829

I was the core-logic and design-pattern developer. Most of the business rules come from my work, and I also did the refactoring that fixed the patterns.

I wrote the README sections on the Factory Method (11 lines), Decorator (4 lines) and Observer (4 lines) patterns.

I wrote the payment package: `PaymentService` (the interface), `CardPayment` and `CashPayment`. It is the Strategy pattern, and the console menu uses it at checkout. I also changed `MouseFactory` and `GamingMouseFactory` so the factory notifies the customer when a mouse is created, which ties the Factory Method to the Observer pattern.

`Order.java` (91 lines) is the central business class. It holds the current mouse, a stack of applied customisations and the order status (`NEW`, `IN_PROGRESS`, `PLACED` or `CANCELLED`). `addCustomisation` rejects duplicates, and `undoLastCustomisation` unwraps the last decorator layer. `pay` refuses closed orders and handles payment failure, and `cancel` closes an order. Every one of these events sends a notification. The console menu calls this class for almost everything.

Later I swapped the PlantUML diagram (210 lines removed) for a draw.io file, `class_diagram.drawio`.

I also split the factories by model. I deleted `GamingMouseFactory` and added `WiredMouseFactory` and `WirelessMouseFactory`. `MouseFactory` became an abstract creator with a `createMouse()` method and an `orderMouse()` template method, so the subclasses now decide which product to build. I updated `OrderingSystem` and the README to match.

In `MouseDecorator` I added 16 lines so it passes name, base price and type through to the wrapped mouse.

Finally, I cleaned up the console menu. The free included options (800 DPI, standard weight and no lighting) can no longer be selected, so only paid customisations get added. Checkout now loops, so the user can retry after a failed payment.

### Student ID: 21658

I was the user-interface and documentation integrator. Most of my work was in the application layer, with some documentation.

My biggest contribution was the console ordering menu, `app/OrderingSystem.java` (165 new lines). It is the only class a user sees. The `run` method shows a welcome message and lets the user place several orders in one session. Each order goes through a factory, gets wrapped in an `Order`, is customised and checked out, and then the user is asked whether to order again. In `chooseFactory`, the user picks Wired ($49.99) or Wireless ($79.99). I create the matching factory and give it the shared `NotificationService`.

The `customise` method offers six options: DPI, lighting, weight, extra buttons, undo and checkout. Each of the first four has its own method (`chooseDpi`, `chooseLighting`, `chooseWeight`, `chooseButtons`) that builds the right decorator around the current mouse. The `alreadyChosen` check blocks a second choice in the same category and tells the user to undo first, which is how the one-option-per-category rule shows up in the interface. At checkout, the user can pay by card, pay in cash or cancel. The chosen option becomes a `CardPayment` or `CashPayment` and is passed to `Order.pay()`. `readChoice` keeps asking until the input is a whole number in range. Letters, empty lines and out-of-range numbers get a message, and the program exits cleanly if the input stream ends.

I also reworded `getDescription()` in `DpiDecorator`, `WeightDecorator`, `LightingDecorator`, `ExtraButtonsDecorator`, `MouseDecorator` and `WirelessMouse`, so the order summary reads as a clean list. In `Main.java` I changed 4 lines so `main` launches `OrderingSystem`.

For documentation, I rewrote the PlantUML class diagram (89 lines added, 123 removed) to match the finished code. It now shows the real methods of `OrderingSystem`, and I removed outdated comments and styling. I updated the README to match the code. I moved the README and the diagram into `src/resources` and deleted the assignment brief `.docx`, so the repository layout matches the submission requirements.

### Student ID: 00020124

I was the OOP-foundation and version-control lead. I built the domain and design-pattern layers that the rest of the application is built on, and I kept the repository organised, merged and submission-ready.

I wrote the `model` package, which establishes Encapsulation, Inheritance, Abstraction and Polymorphism. `Product` is the abstract base holding the private `name`, `description` and `basePrice` fields exposed through public getters; `Mouse` extends it with the `MouseType` connection type; `WiredMouse` and `WirelessMouse` are the concrete subclasses that reuse the base constructor; and the `MouseType` and `OrderStatus` enums provide type-safe input and order state.

I wrote the `customization` package, which implements the Decorator (structural) pattern. `MouseDecorator` is the abstract wrapper that *is-a* `Mouse` and *has-a* `Mouse`, delegating `getDescription()` and `getPrice()` to the wrapped mouse and adding its own cost and description through the abstract `getAdditionalPrice()` and `getAdditionalDescription()`. I wrote the four concrete decorators — `DpiDecorator`, `WeightDecorator`, `LightingDecorator` and `ExtraButtonsDecorator` — each holding its own option value and extra price.

I wrote the `notification` package, which implements the Observer (behavioural) pattern. `Subject` and `Observer` are the two interfaces, `NotificationService` is the concrete subject that keeps the list of observers and loops over them in `notifyObservers()`, and `ConsoleNotifier` is the concrete observer that prints each message.

I wrote the original factory layer as a Factory Method with a single `GamingMouseFactory` choosing the product in a `switch`; the team later split it into `WiredMouseFactory` and `WirelessMouseFactory` so each subclass decides its own product.

I produced the first PlantUML class diagram and the first complete README (product, features, all four patterns and the git-username table), which the team later consolidated and moved into `src/resources`.

Finally I handled version control end-to-end: I initialised the repository and linked it to GitHub, set up the branch/PR workflow, fixed the misconfigured branch-protection ruleset that was blocking every push, and resolved the merge conflicts when the README and resources were consolidated.
