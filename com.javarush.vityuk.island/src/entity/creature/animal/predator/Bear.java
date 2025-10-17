package entity.creature.animal.predator;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByBear;

public class Bear extends Predator {
    public static final String ICON = "\uD83D\uDC3B";
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Bear(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByBear;
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
