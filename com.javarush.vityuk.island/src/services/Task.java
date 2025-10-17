package services;

import entity.Island;
import entity.Location;
import entity.creature.Creature;
import entity.creature.animal.Animal;
import entity.creature.plant.Plant;

public class Task {

    private final Creature creature;
    private final Location location;
    private final Island island;

    public Task(Creature creature, Location location, Island island) {
        this.creature = creature;
        this.location = location;
        this.island = island;
    }

    public void doTask() {
        if (creature instanceof Animal animal) {
            animal.eat(location);
            animal.procreate(location);
            animal.move(island, location);
            animal.die(location);

        } else if (creature instanceof Plant plant) {
            plant.grow(location);
        }
    }
}