package services;

import entity.Island;
import entity.Location;
import entity.creature.Creature;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

public class LifeCycle implements Runnable {

    Island island;
    private Creature creature;

    private Queue<Task> tasks = new ConcurrentLinkedQueue<>();

    public LifeCycle(Island island, Creature creature) {
        this.island = island;
        this.creature = creature;
    }

    @Override
    public void run() {
        for (int x = 0; x < island.getColumnsCount(); x++) {
            for (int y = 0; y < island.getRowsCount(); y++) {
                Location location = island.getLocations()[x][y];
                try {
                    processOneCell(location);
                } catch (Exception e) {
                    e.printStackTrace();
                    System.err.println("OMG. Debug it!");
                    System.exit(0);
                }
            }
        }
    }

    private void processOneCell(Location location) {
        ConcurrentLinkedDeque<Creature> creatures = new ConcurrentLinkedDeque<>(location.getCreatures());
        location.getLock().lock();
        try {
            creatures.forEach(creature -> {
                tasks.add(new Task(creature, location, island));
            });
        } finally {
            location.getLock().unlock();
        }
        tasks.forEach(Task::doTask);
        tasks.clear();
    }
}