package org.example;
import java.util.*;
// Класс объекта лампа.
public class Lamp implements Detail, LampObserver{
    private boolean active; // состояние лампы горит/не горит
    private Color currentColor; // текущий цвет лампы
    private int number; // порядковый номер
    private static int nextNumber = 1; // число след.номера (используется в расчёте порядкового номера)
    public Lamp() {
        this.active = false;
        this.currentColor = null;
        this.number = nextNumber++;
    }
    // Метод обновления состояния лампы в зависимости от состояния кнопки (наблюдатель).
    @Override
    public void update(ButtonState state, Color color) {
        if (state == ButtonState.PRESSED) {
            active = true;
            currentColor = color;
        } else {
            active = false;
            currentColor = null;
        }
    }
    // Метод получения порядкового номера.
    public int getNumber() {
        return number;
    }
    // Метод получения текущего цвета.
    public Color getCurrentColor() {
        return currentColor;
    }
    // Отрисовка лампы.
    @Override
    public String render() {
        if (!active) return "L";
        return "L_" + currentColor.name().charAt(0);
    }
    // Метод принятия (для посетителя).
    @Override
    public void accept(Visitor visitor) {
        visitor.visitLamp(this);
    }
}

