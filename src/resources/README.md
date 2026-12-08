# Gaming Mouse Ordering System

## Product type

Gaming mouse.

## Design patterns

### Creational: Factory Method

We used the Factory Method pattern to create the base mouse models. The abstract `MouseFactory` declares `createMouse(MouseType)`, and its subclass `GamingMouseFactory` decides whether to build a `WiredMouse` or a `WirelessMouse`, so `OrderingSystem` only ever receives a `Mouse` and never calls a concrete constructor itself. This keeps object creation in one place: to add a new model later, such as an ergonomic or a left-handed mouse, we only add a new `Mouse` subclass, a new `MouseType` value and one case in the factory, without touching the ordering, customisation or payment code.
