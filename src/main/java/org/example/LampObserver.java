package org.example;
// Общий интерфейс наблюдателя (лампа).
public interface LampObserver {
    // Метод обновления состояния лампы в зависимости от состояния кнопки.
    void update(ButtonState state, Color color);
}

