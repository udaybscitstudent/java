<h1 align="center">☕ Java Swing</h1>

<p align="center">   <b>GUI (Graphical User Interface) Programming in Java</b> </p>

---

## 📌 Introduction

Swing is a part of Java Foundation Classes (JFC) used to develop Graphical User Interface (GUI) applications in Java.

It provides lightweight, platform-independent components such as buttons, labels, text fields, checkboxes, tables, and menus.

## ✨ Features of Swing

- Platform Independent
- Lightweight Components
- Rich GUI Components
- Event Handling
- Customizable Look and Feel
- MVC Architecture
- Easy Desktop Application Development

## 📂 Swing Components

| Component      | Description                           |
| -------------- | ------------------------------------- |
| JFrame         | Creates the main application window.  |
| JPanel         | Groups multiple components.           |
| JLabel         | Displays text or images.              |
| JButton        | Creates a clickable button.           |
| JTextField     | Accepts single-line input.            |
| JTextArea      | Accepts multiline input.              |
| JPasswordField | Accepts password input.               |
| JCheckBox      | Allows multiple selections.           |
| JRadioButton   | Allows single selection from a group. |
| JComboBox      | Creates a dropdown list.              |
| JTable         | Displays data in tabular form.        |
| JOptionPane    | Displays dialog boxes.                |

## 📚 Important Topics

1. Introduction to Swing
2. Swing Component Hierarchy
3. JFrame and JPanel
4. JLabel and JButton
5. JTextField and JTextArea
6. JCheckBox and JRadioButton
7. JComboBox and JList
8. Event Handling
9. ActionListener
10. JOptionPane
11. Login Form Using Swing

## 💻 Basic Swing Program

**Program: Create a Simple JFrame**

```java
import javax.swing.*;

public class MyFrame {

    public static void main(String[] args) {

        JFrame frame = new JFrame("My First Application");

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
```

**Explanation:**

- `JFrame` – Creates a window.
- `setSize()` – Sets window dimensions.
- `setVisible()` – Displays the window.
- `setDefaultCloseOperation()` – Closes the application when the window is closed.

## ⚡ Event Handling

Event handling allows a Java application to respond to user actions, such as clicking buttons or selecting options.

Important event-handling interfaces:

- ActionListener
- MouseListener
- KeyListener
- ItemListener
- WindowListener

## 🔄 AWT vs Swing

| AWT                    | Swing                         |
| ---------------------- | ----------------------------- |
| Heavyweight components | Mostly lightweight components |
| Fewer components       | Rich collection of components |
| Less customizable      | Highly customizable           |
| Native OS components   | Mostly Java-based components  |
| Basic GUI development  | Advanced GUI development      |

## 🛠️ Technologies Used

- Language: Java
- GUI Toolkit: Swing
- IDE: VS Code / IntelliJ IDEA / Eclipse
- JDK: Java Development Kit

## 🎯 Learning Objectives

- Understand Java GUI programming.
- Learn Swing components.
- Create interactive desktop applications.
- Understand event handling.
- Develop forms and desktop-based projects.

---


```text

Swing/
│
├── README.md
│
├── Basic_Programs/
│   ├── MyFrame.java
│   ├── LabelExample.java
│   ├── ButtonExample.java
│   └── TextFieldExample.java
│
├── Components/
│   ├── CheckBoxExample.java
│   ├── RadioButtonExample.java
│   ├── ComboBoxExample.java
│   └── JOptionPaneExample.java
│
├── Event_Handling/
│   └── EventExample.java
│
└── Projects/
    └── LoginForm.java

```
---

<p align="center">
&#x20; <b>✨ Keep Learning | Keep Coding | Keep Growing ✨</b>
</p>
