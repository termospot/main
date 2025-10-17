import configuration.CreatureType;
import entity.Island;
import entity.creature.Creature;
import services.DailyTasks;
import services.InitiateCreatures;
import services.Performer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static configuration.Settings.*;

public class Application {
    public static void main(String[] args) throws InterruptedException {
        // ТОЧКА СБОРКИ И СТАРТА МОЕГО ПРИЛОЖЕНИЯ
        // создаём остров
        Island island = new Island(COLUMNS_COUNT, ROWS_COUNT);

        CreatureType[] creatureTypes = CreatureType.values();
        List<InitiateCreatures> initiateCreatures = new ArrayList<>();

        for (CreatureType creatureType : creatureTypes) {
            initiateCreatures.add(new InitiateCreatures(island, creatureType));
        }

        try (ExecutorService executorService = Executors.newFixedThreadPool(8)) {

            System.out.println("Начало жизни на острове");
            for (InitiateCreatures initiateCreature : initiateCreatures) {
                executorService.execute(initiateCreature);
            }
            executorService.shutdown();
        }

/*
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);
        scheduledExecutorService.scheduleWithFixedDelay(new DailyTasks(island), 0, 2, TimeUnit.SECONDS);

        Thread.sleep(10000);
        scheduledExecutorService.shutdown();

        System.out.println("Конец жизни на острове");
*/

        Performer performer = new Performer(island);
        performer.start();

        while (!performer.gameOver) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        performer.shutdown();
    }

}
