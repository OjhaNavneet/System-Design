# Tasks
## Low level design 

1. 🛒 Simple Shopping Cart System
- Goal: Design the classes for a basic e-commerce shopping cart.

Requirements:

A Product class with attributes like ID, name, price, and inventory level.

A ShoppingCart class that can hold multiple products.

The cart must allow methods to add a product, remove a product, and calculate the total price.

The design should ensure that adding a product reduces the inventory level, and removing a product increases it.

- Key LLD Concepts/Patterns to Apply: Encapsulation, Composition (Cart has-a Product list).

2. 🖨️ Multi-Format Printer
Goal: Design a system for a versatile printer that can print different types of documents (e.g., text, images).

Requirements:

A base Document interface/abstract class.

Specific document types like TextDocument and ImageDocument that implement the base.

A Printer class with a printDocument() method.

The design must easily allow adding new document types (like SpreadsheetDocument) without modifying the existing Printer class (Open/Closed Principle).

Key LLD Concepts/Patterns to Apply: Strategy Pattern or Factory Method Pattern, Interface Segregation Principle (ISP), Open/Closed Principle (OCP).

3. 🛡️ User Authentication/Authorization Module
Goal: Design the classes for a simplified system that handles user roles and checks permissions.

Requirements:

A User class with an ID, username, and a list of Roles (e.g., Admin, Editor, Viewer).

A Permission enumeration (e.g., READ, WRITE, DELETE).

A Role class that holds a set of permissions.

An AccessControl service class that takes a User and a desired Permission, and returns true or false based on the user's roles.

Key LLD Concepts/Patterns to Apply: Association, Liskov Substitution Principle (LSP) if you create a hierarchy of roles, Encapsulation.

4. ⛽ Simple Vending Machine State
Goal: Design the core logic for a vending machine that changes behavior based on its internal state.

Requirements:

The vending machine has different states (e.g., IdleState, HasMoneyState, DispenseState).

The primary VendingMachine class holds the current state.

Define an interface for the State and have the concrete state classes implement methods like insertMoney(), selectProduct(), and dispenseProduct(). The state classes should handle the transitions.

Key LLD Concepts/Patterns to Apply: State Pattern, Inheritance/Polymorphism.

5. 🔔 Notification Service
Goal: Design a simple system where users can subscribe to alerts, and an event can trigger notifications across multiple channels (Email, SMS).

Requirements:

A NotificationService class or interface that defines the contract for sending a notification.

Concrete notification channels like EmailNotifier and SMSNotifier that implement the contract.

A User class that can be configured with a list of preferred notifiers.

A SystemEvent class that, when triggered, iterates through the user's notifiers and sends the message.

Key LLD Concepts/Patterns to Apply: Observer Pattern (a simplified version), Dependency Inversion Principle (DIP) (Depend on abstractions, not concretions), Strategy Pattern (or simply implementing an interface).