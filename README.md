# Lab-Assignment-5-SOLID-Principles

## UML Class Diagram

![UML Class Diagram](UML_Diagram.png)

## Problem Description

The original code violates multiple SOLID principles because a single `Order` interface and one `OrderAction` class handle unrelated responsibilities:

1. Total computation
2. Order placement
3. Invoice generation
4. Email notification

This design causes tight coupling and forces clients to depend on methods they may not need.

## SOLID Improvements Applied

1. **Single Responsibility Principle (SRP)**
Each class now has one focused responsibility.

2. **Open/Closed Principle (OCP)**
Behaviors can be extended by adding new implementations of interfaces (for example, SMS notification or another invoice service) without changing existing core logic.

3. **Liskov Substitution Principle (LSP)**
All concrete implementations can replace their interface types without breaking behavior.

4. **Interface Segregation Principle (ISP)**
Large `Order` interface is split into small role-based interfaces.

5. **Dependency Inversion Principle (DIP)**
High-level orchestration depends on abstractions, not concrete classes.