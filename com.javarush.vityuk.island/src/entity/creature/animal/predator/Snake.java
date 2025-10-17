package entity.creature.animal.predator;

import entity.creature.Creature;

import java.util.Map;

import static configuration.Settings.chanceBeEatenBySnake;

public class Snake extends Predator {
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;
    public final static String icon = "\uD83D\uDC0D";

    public Snake(double weight, int speed, double satiety, int x, int y) {
        super(weight, speed, satiety, x, y);
        this.chanceBeEatenBy = chanceBeEatenBySnake;
    }

    @Override
    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }
}
