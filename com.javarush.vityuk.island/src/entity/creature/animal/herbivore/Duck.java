package entity.creature.animal.herbivore;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByDuck;

public class Duck extends Herbivore {
    public static final String ICON = "\uD83E\uDD86";

    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Duck(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByDuck;
    }

}
