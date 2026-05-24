package org.example;
// Общий интерфейс компонентов.
public interface Detail {
    String render(); // отрисовка компонента
    void accept(Visitor visitor); // метод принятия (для посетителя)
}
