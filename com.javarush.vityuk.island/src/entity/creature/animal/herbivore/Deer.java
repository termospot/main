package entity.creature.animal.herbivore;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByDeer;

public class Deer extends Herbivore {
    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Deer(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy= chanceBeEatenByDeer;
    }

    @Override
    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
