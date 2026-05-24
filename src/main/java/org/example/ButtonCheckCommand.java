package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
// Класс - реализация команды: проверка первых пяти кнопок на связанность с лампами.
@Component // превращение в spring bean
public class ButtonCheckCommand implements Command{
    private final ControlPanel panel; // экземпляр панели
    // Конструктор.
    @Autowired // внедрение зависимости
    public ButtonCheckCommand(ControlPanel panel) {
        this.panel = panel;
    }
    // Выполнение команды.
    @Override
    public void execute() {
        for (int i = 1; i < 6; i++) {
            panel.pressButton(i);
            panel.render();
            panel.unpressButton(i);
        }
    }
}
