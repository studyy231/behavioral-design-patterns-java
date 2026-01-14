# Software Architecture Assignment 
---
## Student: Lea Akkaoui
---

## Assignment 2 – Behavioral Design Patterns in Java

## Overview

This project presents a structured implementation and demonstration of **Behavioral Design Patterns** in Java.  
Behavioral patterns focus on **object interaction, responsibility distribution, and communication**, enabling the design of flexible, extensible, and loosely coupled software systems.

The project is implemented as a **Maven-based Java application**, with each pattern isolated in its own package and demonstrated through executable examples.

---

## Project Details

- **Project name:** behavioral-design-patterns-java  
- **Programming language:** Java  
- **Build tool:** Maven  
- **Java version:** JDK 17 or higher  
- **IDE:** IntelliJ IDEA  

---

## Implemented Behavioral Design Patterns

### 1. Strategy Pattern
Defines a family of algorithms, encapsulates each one, and makes them interchangeable at runtime.

**Demonstration:**  
Dynamic selection of payment strategies (Card, Cash) during a checkout process.

---

### 2. Observer Pattern
Establishes a one-to-many dependency so that when one object changes state, all dependent observers are notified automatically.

**Demonstration:**  
A weather station notifying multiple display devices when temperature changes.

---

### 3. Command Pattern
Encapsulates a request as an object, allowing the decoupling of the invoker from the receiver.

**Demonstration:**  
A remote control executing commands to turn a light on and off.

---

### 4. State Pattern
Allows an object to alter its behavior when its internal state changes.

**Demonstration:**  
An order progressing through its lifecycle states: CREATED → PAID → SHIPPED → DELIVERED.

---

### 5. Chain of Responsibility Pattern
Passes a request along a chain of handlers until one handler processes it.

**Demonstration:**  
A request validation pipeline including authentication, rate limiting, and business logic checks.

---

### 6. Template Method Pattern
Defines the skeleton of an algorithm in a base class, letting subclasses implement specific steps.

**Demonstration:**  
Report generation workflow reused for PDF and HTML formats.

---

### 7. Iterator Pattern
Provides a standard way to traverse elements of a collection without exposing its internal structure.

**Demonstration:**  
Custom collection iterated using Java’s enhanced `for` loop.

---

### 8. Mediator Pattern
Centralizes complex communication and control logic between related objects.

**Demonstration:**  
A chat room mediating message exchange between users.

---

## Project Structure
src/main/java/org/example
├── Main.java
└── patterns
├── strategy
├── observer
├── command
├── state
├── chain
├── template
├── iterator
└── mediator


Each pattern package contains:
- Interfaces and abstractions
- Concrete implementations
- A `*Demo` class illustrating runtime behavior

---

## UML and Design Representation

The design of this project follows the **standard UML class diagram structures** associated with each Behavioral Design Pattern.  
Although no UML diagrams are included as image files, the code structure directly maps to canonical UML representations described in software architecture literature.

Below is a conceptual overview of how UML concepts are reflected in the implementation:

### Strategy Pattern (UML Concept)
- **Context** → `Checkout`
- **Strategy interface** → `PaymentStrategy`
- **Concrete strategies** → `CardPayment`, `CashPayment`

This corresponds to the UML pattern where the context maintains a reference to a strategy interface and delegates behavior dynamically.

---

### Observer Pattern (UML Concept)
- **Subject interface** → `Subject`
- **Observer interface** → `Observer`
- **Concrete subject** → `WeatherStation`
- **Concrete observers** → `PhoneDisplay`

The implementation follows the UML one-to-many association between `Subject` and `Observer`.

---

### Command Pattern (UML Concept)
- **Command interface** → `Command`
- **Concrete commands** → `TurnOnCommand`, `TurnOffCommand`
- **Receiver** → `Light`
- **Invoker** → `RemoteControl`

This mirrors the UML decoupling of request invocation from execution.

---

### State Pattern (UML Concept)
- **Context** → `Order`
- **State interface** → `OrderState`
- **Concrete states** → `CreatedState`, `PaidState`, `ShippedState`, `DeliveredState`

The UML state transition logic is implemented through composition rather than conditional branching.

---

### Chain of Responsibility Pattern (UML Concept)
- **Handler (abstract class)** → `Handler`
- **Concrete handlers** → `AuthHandler`, `RateLimitHandler`, `BusinessLogicHandler`

Handlers are linked dynamically, matching the UML chain structure.

---

### Template Method Pattern (UML Concept)
- **Abstract class** → `ReportGenerator`
- **Concrete subclasses** → `PdfReport`, `HtmlReport`

The algorithm skeleton is fixed in the abstract class, with subclass-specific steps overriding designated methods.

---

### Iterator Pattern (UML Concept)
- **Iterable collection** → `NameCollection`
- **Iterator implementation** → inner `NameIterator`

Encapsulation of traversal logic aligns with UML iterator roles.

---

### Mediator Pattern (UML Concept)
- **Mediator interface** → `Mediator`
- **Concrete mediator** → `ChatRoom`
- **Colleagues** → `User`


---


## How to Run the Application
1. Open the project in **IntelliJ IDEA**
2. Ensure the correct JDK (17+) is configured
3. Navigate to: src/main/java/org/example/Main.java
4. Click the **Run (▶)** 

