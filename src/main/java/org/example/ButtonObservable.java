package org.example;
// Интерфейс наблюдаемого объекта (кнопка).
public interface ButtonObservable {
    void addObserver(LampObserver observer, Color color); // добавление наблюдателя
    void notifyObservers(); // оповещение наблюдателей
}
