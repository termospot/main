package entity.creature.animal.predator;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenByWolf;

public class Wolf extends Predator {
    public static final String ICON = "\uD83D\uDC3A";

    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Wolf(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenByWolf;
    }

    @Override
    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return super.getChanceBeEatenBy();
    }
}
