package org.example;
import org.springframework.stereotype.Component;
// Класс-реализация посетителя.
@Component // превращение в spring bean
public class PrintVisitor implements Visitor{
    // Печать компонента с основными опознавательными сведениями.
    @Override
    public void visitButton(Button button) {System.out.println("- button No " + button.getNumber() + ";");} // посещение кнопки
    public void visitLamp(Lamp lamp) {System.out.println("- lamp No " + lamp.getNumber() +
            " and colored " + lamp.getCurrentColor() + ";");} // посещение лампы
}

