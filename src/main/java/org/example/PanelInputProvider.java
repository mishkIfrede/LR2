package org.example;
import org.springframework.stereotype.Component;

import java.util.Scanner;
// Класс - организатор ввода параметров панели.
public class PanelInputProvider {
    // Метод ввода ширины панели.
    public int getWidth() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter width of the panel: ");
        return in.nextInt();
    }
    // Метод ввода высоты панели.
    public int getHeight() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter height of the panel: ");
        return in.nextInt();
    }
}
