package entity;

import entity.creature.Creature;
import entity.creature.animal.Animal;
import entity.creature.plant.Plant;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static configuration.Settings.classesMap;

public class Location {

    private int x;
    private int y;

    private List<Creature> creatures = new CopyOnWriteArrayList<>();
    private final Lock lock = new ReentrantLock(true);

    public Lock getLock() {
        return lock;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public List<Creature> getCreatures() {
        return creatures;
    }

    public void setCreatures(List<Creature> creatures) {
        this.creatures = creatures;
    }

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }


    public void statistic(int i, int j) {
        List<Class<? extends Creature>> classesList = classesMap.values().stream().toList();

        for (int k = 0; k < classesList.size(); k++) {
            int numberCreatures;

            numberCreatures = creaturesNumber(creatures, classesList.get(k));

            if (k < 1) {
                System.out.print("Клетка [" + i + ", " + j + "]: " + classesList.get(k).getSimpleName() + " - " + numberCreatures + ", ");
            } else if (k < classesList.size() - 1) {
                System.out.print(classesList.get(k).getSimpleName() + " - " + numberCreatures + ", ");
            } else {
                System.out.print(classesList.get(k).getSimpleName() + " - " + numberCreatures + ". ");
            }

        }
        System.out.println();
    }

    // Количество животных определённого вида в списке
    public int creaturesNumber(List<Creature> creatures, Class<? extends Creature> aClass) {
        int numberCreatures = 0;
        for (Creature creature : creatures) {
            if ((aClass.equals(Plant.class)) && (creature.getClass().equals(Plant.class))) {
                if (((Plant) creature).isAlive()) {
                    numberCreatures++;
                }
            } else if (creature.getClass().equals(aClass) && ((Animal) creature).isAlive()) {
                numberCreatures++;
            }
        }
        return numberCreatures;
    }

    // Общий вес животных определённого вида в списке
    public double creaturesWeight(List<Creature> creatures, Class<? extends Creature> aClass) {
        double weightOfCreatures = 0d;
        for (Creature creature : creatures) {
            if ((aClass.equals(Plant.class)) && (creature.getClass().equals(Plant.class))) {
                if (((Plant) creature).isAlive()) {
                    weightOfCreatures += ((Plant) creature).getWeight();
                }
            } else if (creature.getClass().equals(aClass) && ((Animal) creature).isAlive()) {
                weightOfCreatures += ((Animal) creature).getWeight();
            }
        }
        return weightOfCreatures;
    }

    public int creaturesKids(List<Creature> creatures, Class<? extends Creature> aClass) {
        int numberKids = 0;
        for (Creature creature : creatures) {
            if (!(aClass.equals(Plant.class)) && creature.getClass().equals(aClass)) {
                if (((Animal) creature).isProcreated())
                    numberKids++;
            }
        }
        return numberKids / 2;
    }

    public void addCreature(Creature animal) {
        creatures.add(animal);
    }

    public void removeCreature(Animal animal) {
        creatures.remove(animal);
    }

}
