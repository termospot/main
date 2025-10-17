package entity.creature.animal.herbivore;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByMouse;

public class Mouse extends Herbivore {
    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Mouse(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByMouse;
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
