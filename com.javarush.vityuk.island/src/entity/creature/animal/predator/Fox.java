package entity.creature.animal.predator;

import configuration.Settings;
import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByFox;

public class Fox extends Predator {
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Fox(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByFox;
    }

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }

}
