package services;

import configuration.Settings;
import entity.Island;
import entity.Location;
import entity.creature.Creature;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Performer extends Thread {

    private Island island;
    private ScheduledExecutorService mainPool;
    private final ExecutorService servicePool;
    public boolean gameOver = false;
    AtomicInteger dayCounter = new AtomicInteger(0);
    //        private Statistic statistic;
    private boolean shutdownRequested = false;  // Флаг для запрета новых задач в пул

    public Performer(Island island) {
        this.island = island;
        this.mainPool = Executors.newScheduledThreadPool(4); // Пул для планирования выполнения шагов игры
        this.servicePool = Executors.newFixedThreadPool(4);  // Пул для параллельной обработки существ
//            this.statistic = new Statistic(island);
    }

    @Override
    public void run() {

//            island.setInitialAnimalCount();
        System.out.println("Игра началась");

        mainPool.scheduleWithFixedDelay(this::runGameStep, 0, 1, TimeUnit.SECONDS);
    }

    private void runGameStep() {
        if (!gameOver && dayCounter.get() < Settings.DAYS_OF_LIFE) {
            try {
                runCircleLifeForAllCreatures();

                //dayCounter++;
                dayCounter.incrementAndGet();
                System.out.println("День: " + dayCounter);
                island.statistic();
//                    statistic.update(dayCounter.get());

                // new Statistic(island).createStatistic(dayCounter);

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            if (!gameOver) {
                gameOver = true;
                shutdownRequested = true;  // Устанавливаем флаг, чтобы запретить отправку новых задач
                System.out.println("Максимальное количество дней достигнуто. Игра завершена.");
                shutdown();
            }
        }
    }

    private void runCircleLifeForAllCreatures() {
        // Задачи на один день: для каждого существа вызываем обработку
        for (int x = 0; x < island.getColumnsCount(); x++) {
            for (int y = 0; y < island.getRowsCount(); y++) {
                Location location = island.getLocations()[x][y];

                // Для каждого существа на локации создаем новый CircleLife и запускаем его
                for (Creature creature : location.getCreatures()) {
                    if (!servicePool.isShutdown() && !shutdownRequested) {  // Проверяем, не завершен ли пул
                        LifeCycle circleLife = new LifeCycle(island, creature);
                        servicePool.submit(circleLife);  // Используем servicePool для параллельной обработки существ
                    }
                }
            }
        }
    }

    public void shutdown() {
        mainPool.shutdown();
        servicePool.shutdown();

        try {
            if (!mainPool.awaitTermination(60, TimeUnit.SECONDS)) {
                mainPool.shutdownNow();
            }
            if (!servicePool.awaitTermination(60, TimeUnit.SECONDS)) {
                servicePool.shutdownNow();
            }
        } catch (InterruptedException e) {
            mainPool.shutdownNow();
            servicePool.shutdownNow();
        }
        //System.exit(0);  // Принудительно завершает программу
    }
}

