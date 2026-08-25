# 📚 Modular Enterprise Library Management System

An enterprise-grade, package-structured Object-Oriented Programming (OOP) implementation in Java. Built with strict adherence to domain encapsulation, role-based inheritance, and service-layer separation.

## 🏗️ Architecture & Package Breakdown

The application follows the **Separation of Concerns (SoC)** architectural pattern:

```text
src/
├── main/
│   └── Main.java              # Application driver & interactive menu
├── models/
│   ├── User.java              # Abstract base user model
│   ├── Student.java           # Concrete subclass with borrowing state
│   ├── Librarian.java         # Concrete subclass with administrative access
│   └── Book.java              # Entity class with encapsulation controls
└── services/
    └── LibraryService.java    # Core business logic layer

🚀 Core OOP Concepts Applied
Encapsulation: Protected entity fields in Book with getter/setter interfaces and status validation.

Inheritance & Abstraction: Extended abstract User class into specialized Student and Librarian roles.

Polymorphism: Dynamic method dispatch via showRole() overriding.

Role-Based Security: Administrative operations protected via secret PIN authentication checks.

🛠️ Tech Stack
Language: Java (JDK 8+)

Architecture: Layered Architecture (Models, Services, Main Driver)

Paradigm: Object-Oriented Programming (OOP)
