package entity.creature.animal;

import configuration.Settings;
import entity.Island;
import entity.Location;
import entity.creature.Creature;
import entity.creature.plant.Plant;
import services.Factory;
import util.Direction;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import static configuration.Settings.maximumAnimalsInLocation;
import static configuration.Settings.typesClassesMap;
import static util.Direction.*;

public abstract class Animal extends Creature {

    double weight;
    int speed;
    double satiety;
    int x;
    int y;
    boolean isAlive = true;
    boolean isProcreated;
    Map<Class<? extends Creature>, Integer> chanceBeEatenBy;

    public Map<Class<? extends Creature>, Integer> getChanceBeEatenBy() {
        return chanceBeEatenBy;
    }

    public Animal() {
    }

    public Animal(double weight, int speed, double satiety, int x, int y) {
        this.weight = weight;
        this.speed = speed;
        this.satiety = satiety;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public boolean isProcreated() {
        return isProcreated;
    }

    public void setProcreated(boolean procreated) {
        isProcreated = procreated;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void eat(Location location) {

        for (Creature creature : location.getCreatures()) {

            if (!creature.getClass().equals(Plant.class) && !this.getClass().equals(creature.getClass()) && ((Animal) creature).isAlive && this.isAlive) {
                int chance = 20;//Settings.chanceBeEatenByWolf.get(creature.getClass());
                if (ThreadLocalRandom.current().nextInt(100) < chance) {
                    ((Animal) creature).isAlive = false;
                    break;
                }
            }

            if (creature.getClass().equals(Plant.class) && ((Plant) creature).isAlive() && this.isAlive) {
                int chance = 20;//this.getChanceBeEatenBy().get(Plant.class);
                if (ThreadLocalRandom.current().nextInt(100) < chance) {
                    ((Plant) creature).setAlive(false);
                    break;
                }
            }
        }

    }

    public boolean move(Island island, Location location) {
        int newX = this.x;
        int newY = this.y;
        int stepSize;
        Direction direction;
        Location newLocation;

        stepSize = ThreadLocalRandom.current().nextInt(this.speed + 1);

        switch (ThreadLocalRandom.current().nextInt(4)) {
            case 0 -> {
                direction = LEFT;
                newX -= stepSize;
            }
            case 1 -> {
                direction = UP;
                newY += stepSize;
            }
            case 2 -> {
                direction = RIGHT;
                newX += stepSize;
            }
            case 3 -> {
                direction = DOWN;
                newY -= stepSize;
            }
        }

        if (newX < 0 || newY < 0 || newX >= Settings.COLUMNS_COUNT || newY >= Settings.ROWS_COUNT ||
                (newX == this.x && newY == this.y)) {
            return false;
        }

        newLocation = island.getLocations()[newX][newY];

        if (newLocation.creaturesNumber(newLocation.getCreatures(), this.getClass()) < maximumAnimalsInLocation.get(this.getClass())) {
            return performMove(location, newLocation);
        }
        return false;
    }

    public boolean performMove(Location location, Location newLocation) {
        location.getLock().lock();
        try {
            location.removeCreature(this);
            newLocation.addCreature(this);
            this.x = newLocation.getX();
            this.y = newLocation.getY();

        } finally {
            location.getLock().unlock();
        }
        return true;
    }

    public void procreate(Location location) {

        location.getLock().lock();
        int creaturesNumber = location.creaturesNumber(location.getCreatures(), this.getClass());
        try {
            int count = 0;
            Animal animal = null;
            Iterator<Creature> iterator = location.getCreatures().iterator();
            while (iterator.hasNext() && count == 0) {
                Creature nextCreature = iterator.next();
                if (!nextCreature.getClass().equals(Plant.class) && nextCreature.getClass().equals(this.getClass())) {
                    animal = (Animal) nextCreature;
                    count++;
//                    if (!this.isProcreated && !animal.isProcreated) {
//                    }
                }
            }

            if (count == 1 && creaturesNumber < maximumAnimalsInLocation.get(this.getClass()) && !this.isProcreated && !animal.isProcreated) {

                Factory factory = new Factory();

                try {
                    Creature creature = factory.createCreature(typesClassesMap.get(this.getClass()), this.x, this.y);
                    ((Animal) creature).setProcreated(true);
                    location.addCreature(creature);
//                        this.isProcreated = true;
//                        animal.isProcreated = true;

                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }

        } finally {
            location.getLock().unlock();
        }

    }

    public void die(Location location) {
        // ДЕФОЛТНАЯ РЕАЛИЗАЦИЯ
        location.getLock().lock();
        try {
            Iterator<Creature> creatureIterator = location.getCreatures().iterator();
            while (creatureIterator.hasNext()) {
                Creature nextCreature = creatureIterator.next();
                if (!nextCreature.getClass().equals(Plant.class)) {
                    if (!((Animal) nextCreature).isAlive()) {
//                        creatureIterator.remove();
                        location.removeCreature((Animal) nextCreature);
                    }
                }
            }
        } finally {
            location.getLock().unlock();
        }

    }

    void decreaseWeight() {
    }


}
