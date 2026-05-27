package org.example;
import org.springframework.context.annotation.*;

@Configuration // указание config-файла
@ComponentScan(basePackages = "org.example") // поиск beans в данной директории
@EnableAspectJAutoProxy(proxyTargetClass = true) // позволяеьт использовать AOP
// Конфигурационный класс.
public class ConfigClass {
    @Bean
    // Bean класса для ввода данных в консоль.
    public PanelInputProvider panelInputProvider() {
        return new PanelInputProvider();
    }
    @Bean
    public RandomComponentFactory randomComponentFactory() {
        return new RandomComponentFactory();
    }
    @Bean
    // Bean класса панели управления.
    public ControlPanel controlPanel(RandomComponentFactory factory, PanelInputProvider inputProvider) {
        int width = inputProvider.getWidth();
        int height = inputProvider.getHeight();
        ControlPanel panel = new ControlPanel(width, height);
        panel.populateRandomly(factory);
        return panel;
    }
    @Bean
    // Bean класса команды проверки кнопок.
    public ButtonCheckCommand buttonCheckCommand(ControlPanel panel) {
        return new ButtonCheckCommand(panel);
    }
}
