package entity.creature.animal.herbivore;

import entity.creature.Creature;

import java.util.Map;

public class Horse extends Herbivore {
    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Horse(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
