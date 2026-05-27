package org.example;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;
import java.util.Scanner;

// Клиентский код.
public class ControlMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ConfigClass.class); // создание контекста
        Scanner in = new Scanner(System.in);
        // Создание панели 5x5.
        System.out.println();
        // PanelInputProvider provider = context.getBean(PanelInputProvider.class);
        // RandomComponentFactory factory = context.getBean(RandomComponentFactory.class);
        System.out.println("Creating panel1...");
        ControlPanel panel1 = context.getBean(ControlPanel.class);
        // Попытка создать второй экземпляр панели (даже не доступен ввод параметров).
        System.out.println("Creating panel2...");
        ControlPanel panel2 = context.getBean(ControlPanel.class);
        System.out.println("Are panel1 and panel2 same object? " + (panel1 == panel2));
        // Отрисовка панели.
        System.out.println("\nA control panel generated. ");
        panel1.render();
        // Запрос на проверку кнопок.
        System.out.println("Wanna execute button check? true/false ");
        boolean ans = in.nextBoolean();
        if (ans) {
            ButtonCheckCommand command = context.getBean(ButtonCheckCommand.class);
            command.execute();
        }
        else {
            System.out.println("Moving on to user input...");
        }
        // Попытка взаимодействия с несуществующей кнопкой.
        System.out.println("Trying to press non-existent button...");
        panel1.pressButton(50);
    }
}