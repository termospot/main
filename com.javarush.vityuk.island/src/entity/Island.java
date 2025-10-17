package entity;

import configuration.CreatureType;
import configuration.Settings;
import entity.creature.Creature;
import entity.creature.animal.Animal;
import entity.creature.animal.predator.Snake;
import entity.creature.plant.Plant;
import services.Factory;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import static configuration.Settings.*;

public class Island {

    private int columnsCount;
    private int rowsCount;
    private Location[][] Locations;

    public Location[][] getLocations() {
        return Locations;
    }

    public int getColumnsCount() {
        return columnsCount;
    }

    public int getRowsCount() {
        return rowsCount;
    }

    public Island(int columnsCount, int rowsCount) {
        this.columnsCount = columnsCount;
        this.rowsCount = rowsCount;
        this.Locations = new Location[columnsCount][rowsCount];
        for (int i = 0; i < Locations.length; i++) {
            for (int j = 0; j < Locations[i].length; j++) {
                Locations[i][j] = new Location(i, j);
            }
        }
    }

    public void statistic() {
        // подсчёт всего на острове
        List<Class<? extends Creature>> classesList = classesMap.values().stream().toList();

        System.out.println("-".repeat(200));

        for (int k = 0; k < classesList.size(); k++) {
            int numberCreatures = 0;
            for (Location[] locations : Locations) {
                for (int j = 0; j < locations.length; j++) {
                    numberCreatures = locations[j].creaturesNumber(locations[j].getCreatures(), classesList.get(k));
                }
            }
            if (k < 1) {
                System.out.print("Всего на острове: " + icon.get(classesList.get(k)) + " - " + numberCreatures + ", ");
            } else if (k < classesList.size() - 1) {
                System.out.print(icon.get(classesList.get(k)) + " - " + numberCreatures + ", ");
            } else {
                System.out.println(icon.get(classesList.get(k)) + " - " + numberCreatures + ". ");
            }
        }
        System.out.println("-".repeat(200));

    }

    public void statisticOnCells() {
        // подсчёт по клеткам

        for (int i = 0; i < Locations.length; i++) {
            for (int j = 0; j < Locations[i].length; j++) {
                Locations[i][j].statistic(i, j);
            }
        }
    }

}
