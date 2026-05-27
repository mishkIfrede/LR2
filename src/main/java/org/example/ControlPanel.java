package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.*;

// @Component // больше не компонент
@Scope("singleton") // создаём единственный экземлпяр
// Класс объекта панели управления.
public class ControlPanel {
    private final int width; // ширина панели
    private final int height; // высота панели
    private final Detail[][] grid; // матрица объектов на панели
    private final List<Button> buttons = new ArrayList<>(); // список существующих кнопок
    private final List<Lamp> lamps = new ArrayList<>(); // список существующих ламп
    private final Map<Integer, Button> buttonMap = new HashMap<>(); // список кнопок (с порядковыми номерами)

    @Autowired
    private PrintVisitor printer;
    // @Autowired // зависимость внедряется в конфиге, так как фабрика теперь Spring bean
    // private RandomComponentFactory factory;  // Внедряем фабрику

    // Конструктор.
    public ControlPanel(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Detail[height][width];
    }
    // Заполнение панели рандомными объектами.
    public void populateRandomly(RandomComponentFactory factory) {
        Random rand = new Random();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Detail component = factory.createDetail();
                grid[y][x] = component;

                if (component instanceof Button) {
                    Button btn = (Button) component;
                    buttons.add(btn);
                    buttonMap.put(btn.getNumber(), btn);
                } else if (component instanceof Lamp) {
                    lamps.add((Lamp) component);
                }
            }
        }
        configureRandomLinks();
    }
    // Рандомное связывание ламп с кнопками.
    private void configureRandomLinks() {
        if (buttons.isEmpty() || lamps.isEmpty()) return;

        Random rand = new Random();
        for (Button button : buttons) {
            int linksCount = rand.nextInt(Math.min(lamps.size(), 3)) + 1;
            Set<Lamp> linked = new HashSet<>();

            for (int i = 0; i < linksCount && linked.size() < lamps.size(); i++) {
                Lamp lamp = lamps.get(rand.nextInt(lamps.size()));
                if (!linked.contains(lamp)) {
                    Color color = Color.random();
                    button.addObserver(lamp, color);
                    linked.add(lamp);
                }
            }
        }
    }
    // Действие нажатия кнопки.
    public boolean pressButton(int buttonNumber) {
        Button button = buttonMap.get(buttonNumber);
        if (button == null) {
            System.out.println("\nButton No " + buttonNumber + " is not found.");
            return false;
        }

        if (button.isPressed()) {
            System.out.println("\nButton No " + buttonNumber + " is already pressed.");
            return false;
        }

        button.press();
        System.out.println("\nYou have pressed button No " + buttonNumber + ".");
        return true;
    }
    // Действие отпущения кнопки.
    public boolean unpressButton(int buttonNumber) {
        Button button = buttonMap.get(buttonNumber);
        if (button == null) {
            System.out.println("\nButton No " + buttonNumber + " is not found.");
            return false;
        }

        if (!button.isPressed()) {
            System.out.println("\nButton No " + buttonNumber + " is already unpressed.");
            return false;
        }

        button.unpress();
        System.out.println("\nYou have unpressed button No " + buttonNumber + ".");
        return true;
    }

    // Отрисмовка панели и списка всех действующих элементов.
    public void render() {
        System.out.println("\nCurrent panel state: ");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                System.out.print(grid[y][x].render() + " ");
            }
            System.out.println();
        }
        System.out.println("\nList of active elements: ");
        // PrintVisitor printer = new PrintVisitor();
        for (Button button : buttons) {
            if (button.isPressed()) {
                button.accept(printer);
            }
        }
        for (Lamp lamp : lamps) {
            if (lamp.getCurrentColor() != null) {
                lamp.accept(printer);
            }
        }
    }
    // Метод получения ширины.
    public int getWidth() {
        return width;
    }
    // Метод получения высоты.
    public int getHeight() {
        return height;
    }
}
