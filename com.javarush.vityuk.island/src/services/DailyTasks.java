package services;

import entity.Island;
import entity.Location;
import entity.creature.Creature;
import entity.creature.animal.Animal;
import entity.creature.plant.Plant;

import java.util.concurrent.ConcurrentLinkedDeque;

public class DailyTasks implements Runnable {
    Island island;

    public DailyTasks(Island island) {
        this.island = island;
    }

    @Override
    public void run() {
        island.statisticOnCells();

        System.out.println("После роста травы:");
        island.statistic();
        System.out.println("После поедания:");
        island.statistic();
        System.out.println("После размножения:");
        island.statistic();
//        System.out.println("После переходов:");

   /*     for (int y = 0; y < island.getRowsCount(); y++) {
            for (int x = 0; x < island.getColumnsCount(); x++) {
                Location location = island.getLocations()[y][x];
                try {
                    ConcurrentLinkedDeque<Creature> creatures = new ConcurrentLinkedDeque<>(location.getCreatures());
                    location.getLock().lock();
                    for (Creature creature : creatures) {
                        try {
                            if (creature instanceof Animal) {
                                ((Animal) creature).move(island);
                            }
                        } finally {
                            location.getLock().unlock();
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    System.err.println("OMG. Debug it!");
                    System.exit(0);
                }
            }
        }
        island.statistic();
*/
    }

}
