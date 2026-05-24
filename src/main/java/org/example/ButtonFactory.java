package org.example;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
// Частная фабрика объектов-кнопок.
@Component // превращение в spring bean
@Scope("prototype") // создаём новый экземпляр каждый раз
public class ButtonFactory extends DetailFactory {
    @Override
    public Detail createDetail() {
        return new Button();
    }
}
