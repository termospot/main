package entity.creature.animal.herbivore;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByBuffalo;

public class Buffalo extends Herbivore {
    public static final String ICON = "\uD83D\uDC1B";

    public Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Buffalo(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByBuffalo;
    }

    @Override
    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
