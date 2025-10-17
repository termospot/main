package services;

import configuration.CreatureType;
import entity.Island;

import java.util.concurrent.ThreadLocalRandom;

import static configuration.Settings.*;

public class InitiateCreatures implements Runnable {

    Island island;
    CreatureType creatureType;

    public InitiateCreatures(Island island, CreatureType creatureType) {
        this.island = island;
        this.creatureType = creatureType;
    }

    public void run() {
        Factory factory = new Factory();
        for (int i = 0; i < island.getLocations().length; i++) {
            for (int j = 0; j < island.getLocations()[i].length; j++) {
                int initNumber = ThreadLocalRandom.current().nextInt(50, 80) * maximumAnimalsInLocation.get(classesMap.get(creatureType)) / 100;
                // альтернативный вариант: взять из настроек начальное число существ на одной клетке карты
//                int initNumber = initialAnimalsInLocation.get(classesMap.get(creatureType));
                synchronized (island.getLocations()[i][j]) {
                    for (int k = 0; k < initNumber; k++) {
                        try {
                            island.getLocations()[i][j].getCreatures().add(factory.createCreature(creatureType, i, j));
                        } catch (NoSuchMethodException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }
}
