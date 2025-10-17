package entity.creature.animal.herbivore;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenBySheep;

public class Sheep extends Herbivore {
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Sheep(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenBySheep;
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
