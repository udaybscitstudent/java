<div align="center">

# 🌟 INHERITANCE IN JAVA

### 🔷 Object-Oriented Programming (OOP)

![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![OOP](https://img.shields.io/badge/Concept-Inheritance-blue?style=for-the-badge)

</div>

## 📌 What is Inheritance?

Inheritance is an important concept of Object-Oriented Programming (OOP).

It allows one class to acquire the properties and methods of another class.

- **Parent Class (Super Class):** The class whose properties are inherited.
- **Child Class (Sub Class):** The class that inherits properties from another class.
- **extends:** Keyword used to inherit a class in Java.

## 🎯 Advantages of Inheritance

- Code Reusability
- Method Overriding
- Reduces Code Duplication
- Supports Runtime Polymorphism
- Makes Code Easier to Maintain

## 📚 Types of Inheritance

1. Single Inheritance
2. Multilevel Inheritance
3. Hierarchical Inheritance
4. Multiple Inheritance (Not supported through classes in Java)
5. Hybrid Inheritance (Can be achieved using interfaces)

## 💻 Syntax

```java
class Parent {
    // Properties and methods
}

class Child extends Parent {
    // Additional properties and methods
}
```

## 🔹 Example: Single Inheritance

```java
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();
        d.bark();
    }
}
```

**Output:**

```text
Animal is eating
Dog is barking
```

## 🔹 Types of Inheritance with Examples

| Type | Description |
|---|---|
| Single | One child inherits one parent class. |
| Multilevel | A class inherits from another child class. |
| Hierarchical | Multiple child classes inherit one parent class. |
| Multiple | One class inherits multiple parent classes (not supported through Java classes). |
| Hybrid | Combination of multiple inheritance types (achievable using interfaces). |

## 🔑 Important Keywords

| Keyword | Description |
|---|---|
| `extends` | Used to inherit a class. |
| `super` | Used to access parent class members and constructors. |
| `this` | Refers to the current class object. |
| `implements` | Used to implement interfaces. |

## ⚡ Important Points

- Java supports single, multilevel, and hierarchical inheritance through classes.
- Constructors are not inherited.
- Private members cannot be accessed directly by child classes.
- Java does not support multiple inheritance through classes.
- Inheritance supports code reusability.

## 🎓 Conclusion

Inheritance is one of the four major pillars of OOP in Java. It helps developers reuse existing code, reduce duplication, and build relationships between classes.

---

<div align="center">

### 🚀 Keep Learning & Keep Coding!

**Happy Coding! ☕**

</div>