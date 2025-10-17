package entity.creature.plant;

import configuration.CreatureType;
import entity.Location;
import entity.creature.Creature;
import services.Factory;

import java.util.concurrent.ThreadLocalRandom;

import static configuration.Settings.maximumAnimalsInLocation;

public class Plant extends Creature {
    public double weight;
    boolean isAlive = true;
    public static final String ICON = "uD83D\u1F33F";

    public Plant(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public void grow(Location location) {

        int countPlant = 0;
        int numberNewPlant;
        this.weight += 0.1;
        numberNewPlant = maximumAnimalsInLocation.get(Plant.class) - location.creaturesNumber(location.getCreatures(), this.getClass());
//                numberNewPlant = Math.min(maximumAnimalsInLocation.get(Plant.class) - countPlant, countPlant);
        Factory factory = new Factory();
        while (numberNewPlant > 0) {
            try {
                location.getCreatures().add(factory.createCreature(CreatureType.PLANT, 0, 0));
                numberNewPlant--;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
