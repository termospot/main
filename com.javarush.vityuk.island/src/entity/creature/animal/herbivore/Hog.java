package entity.creature.animal.herbivore;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByHog;

public class Hog extends Herbivore {
    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Hog(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByHog;
    }

    }
