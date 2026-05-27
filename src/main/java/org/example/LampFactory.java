package org.example;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
// Частная фабрика объектов-ламп.
@Component // превращение в spring bean
// @Scope("prototype") // больше не прототип
public class LampFactory extends DetailFactory{
    @Override
    public Detail createDetail() {
        return new Lamp();
    }
}
