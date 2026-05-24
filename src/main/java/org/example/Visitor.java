package org.example;
// Общий интерфейс наблюдателя.
public interface Visitor {
    void visitButton(Button button); // "посещение" кнопки
    void visitLamp(Lamp lamp); // "посещение" лампы
}

