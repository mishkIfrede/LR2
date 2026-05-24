package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Random;
// Фабрика создания рандомного объекта.
@Component // превращение в spring bean
public class RandomComponentFactory extends DetailFactory {
    private final Random random = new Random();
    @Autowired // внедрение зависимости
    private ButtonFactory buttonFactory;
    @Autowired // внедрение зависимости
    private LampFactory lampFactory;
    @Override
    public Detail createDetail() {
        return random.nextBoolean() ? buttonFactory.createDetail() : lampFactory.createDetail();
    }
}

