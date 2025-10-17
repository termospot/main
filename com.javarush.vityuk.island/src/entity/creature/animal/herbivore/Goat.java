package entity.creature.animal.herbivore;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByGoat;

public class Goat extends Herbivore {
    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Goat(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByGoat;
    }

}
