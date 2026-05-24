package org.example;
import java.util.*;
// Класс объекта кнопка.
public class Button implements Detail, ButtonObservable {
    private ButtonState state; // состояние кнопки нажата/отпущена
    private Map<LampObserver, Color> observers; // список ламп-наблюдателей
    private int number; // порядковый номер кнопки
    private static int nextNumber = 1; // число след.номера (используется в расчёте порядкового номера)
    // Конструктор.
    public Button() {
        this.state = ButtonState.NOT_PRESSED;
        this.observers = new HashMap<>();
        this.number = nextNumber++;
    }
    // Метод добавления наблюдателя (лампа).
    @Override
    public void addObserver(LampObserver observer, Color color) {
        observers.put(observer, color);
    }
    // Метод уведомления всех привязанных наблюдателей.
    @Override
    public void notifyObservers() {
        for (Map.Entry<LampObserver, Color> entry : observers.entrySet()) {
            LampObserver observer = entry.getKey();
            Color color = entry.getValue();
            observer.update(state, color);
        }
    }
    // Нажатие кнопки.
    public void press() {
        state = ButtonState.PRESSED;
        notifyObservers();
    }
    // Отпущение кнопки.
    public void unpress() {
        state = ButtonState.NOT_PRESSED;
        notifyObservers();
    }
    // Проверка состояния кнопки.
    public boolean isPressed() {
        return (state == ButtonState.PRESSED);
    }
    // Метод получения порядкового номера кнопки.
    public int getNumber() {
        return number;
    }
    // Отрисовка кнопки.
    @Override
    public String render() {
        return (state == ButtonState.PRESSED) ? "o" : "O";
    }
    // Метод принятия для посетителя.
    @Override
    public void accept(Visitor visitor) {
        visitor.visitButton(this);
    }
}
