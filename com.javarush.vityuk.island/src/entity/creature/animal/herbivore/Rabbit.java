package entity.creature.animal.herbivore;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByRabbit;

public class Rabbit extends Herbivore {
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Rabbit(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByRabbit;
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
