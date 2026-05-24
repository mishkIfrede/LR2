package org.example;
import java.util.*;
// Перечисление возможных цветов ламп.
public enum Color {
    RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, PINK;
    static Color random() {
        return values()[new Random().nextInt(values().length)];
    }
}
