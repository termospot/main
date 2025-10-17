package configuration;

import entity.creature.Creature;
import entity.creature.animal.herbivore.*;
import entity.creature.animal.predator.*;
import entity.creature.plant.Plant;

import java.util.HashMap;
import java.util.Map;

import static configuration.CreatureType.*;

public class Settings {
    // размеры острова
    public final static int COLUMNS_COUNT = 100;
    public final static int ROWS_COUNT = 20;

    // Количество дней жизни
    public final static int DAYS_OF_LIFE = 50;

    // Справочник классов
    public final static Map<CreatureType, Class<? extends Creature>> classesMap = new HashMap<>();

    static {
        classesMap.put(WOLF, Wolf.class);
        classesMap.put(SNAKE, Snake.class);
        classesMap.put(DUCK, Duck.class);
        classesMap.put(CATERPILLAR, Caterpillar.class);
        classesMap.put(PLANT, Plant.class);
        classesMap.put(BUFFALO, Buffalo.class);
        classesMap.put(DEER, Deer.class);
        classesMap.put(GOAT, Goat.class);
        classesMap.put(HOG, Hog.class);
        classesMap.put(HORSE, Horse.class);
        classesMap.put(MOUSE, Mouse.class);
        classesMap.put(RABBIT, Rabbit.class);
        classesMap.put(SHEEP, Sheep.class);
        classesMap.put(BEAR, Bear.class);
        classesMap.put(EAGLE, Eagle.class);
        classesMap.put(FOX, Fox.class);
    }

    // Справочник классов 2
    public final static Map<Class<? extends Creature>, CreatureType> typesClassesMap = new HashMap<>();

    static {
        typesClassesMap.put(Wolf.class, WOLF);
        typesClassesMap.put(Snake.class, SNAKE);
        typesClassesMap.put(Duck.class, DUCK);
        typesClassesMap.put(Caterpillar.class, CATERPILLAR);
        typesClassesMap.put(Plant.class, PLANT);
        typesClassesMap.put(Buffalo.class, BUFFALO);
        typesClassesMap.put(Deer.class, DEER);
        typesClassesMap.put(Goat.class, GOAT);
        typesClassesMap.put(Hog.class, HOG);
        typesClassesMap.put(Horse.class, HORSE);
        typesClassesMap.put(Mouse.class, MOUSE);
        typesClassesMap.put(Rabbit.class, RABBIT);
        typesClassesMap.put(Sheep.class, SHEEP);
        typesClassesMap.put(Bear.class, BEAR);
        typesClassesMap.put(Eagle.class, EAGLE);
        typesClassesMap.put(Fox.class, FOX);
    }

    // Справочник иконок
    public final static Map<Class<? extends Creature>, String> icon = new HashMap<>();

    // 🐃, 🐻, 🐎, 🦌, 🐗, 🐑, 🐐, 🐺, 🐍, 🦊, 🦅, 🐇, 🦆, 🐁, 🐛
    static {
        icon.put(Wolf.class, "\uD83D\uDC3A"); // 🐺
        icon.put(Snake.class, "\uD83D\uDC0D"); // 🐍
        icon.put(Duck.class, "\uD83E\uDD86"); // 🦆
        icon.put(Caterpillar.class, "\uD83D\uDC1B"); // 🐛
        icon.put(Plant.class, "\uD83C\uDF32"); // 🌲
        icon.put(Buffalo.class, "\uD83D\uDC03"); // 🐃
        icon.put(Deer.class, "\uD83E\uDD8C"); // 🦌
        icon.put(Goat.class, "\uD83D\uDC10"); // 🐐
        icon.put(Hog.class, "\uD83D\uDC17"); // 🐗
        icon.put(Horse.class, "\uD83D\uDC0E"); // 🐎
        icon.put(Mouse.class, "\uD83D\uDC01"); // 🐁
        icon.put(Rabbit.class, "\uD83D\uDC07"); // 🐇
        icon.put(Sheep.class, "\uD83D\uDC11"); // 🐑
        icon.put(Bear.class, "\uD83D\uDC3B"); // 🐻
        icon.put(Eagle.class, "\uD83E\uDD85"); // 🦅
        icon.put(Fox.class, "\uD83E\uDD8A"); // 🦊
    }

    // Вес одного животного, кг
    public static final Map<Class<? extends Creature>, Double> weight = new HashMap<>();

    static {
        weight.put(Wolf.class, 50.0);
        weight.put(Snake.class, 15.0);
        weight.put(Duck.class, 1.0);
        weight.put(Caterpillar.class, 0.01);
        weight.put(Plant.class, 1.0);
        weight.put(Buffalo.class, 700.0);
        weight.put(Deer.class, 300.0);
        weight.put(Goat.class, 60.0);
        weight.put(Hog.class, 400.0);
        weight.put(Horse.class, 400.0);
        weight.put(Mouse.class, 0.05);
        weight.put(Rabbit.class, 2.0);
        weight.put(Sheep.class, 70.0);
        weight.put(Bear.class, 500.0);
        weight.put(Eagle.class, 6.0);
        weight.put(Fox.class, 8.0);
    }


    // Максимальное количество животных этого вида на одной клетке
    public final static Map<Class<? extends Creature>, Integer> maximumAnimalsInLocation = new HashMap<>();

    static {
        maximumAnimalsInLocation.put(Wolf.class, 30);
        maximumAnimalsInLocation.put(Snake.class, 30);
        maximumAnimalsInLocation.put(Fox.class, 30);
        maximumAnimalsInLocation.put(Bear.class, 5);
        maximumAnimalsInLocation.put(Eagle.class, 20);
        maximumAnimalsInLocation.put(Horse.class, 20);
        maximumAnimalsInLocation.put(Deer.class, 20);
        maximumAnimalsInLocation.put(Rabbit.class, 150);
        maximumAnimalsInLocation.put(Mouse.class, 500);
        maximumAnimalsInLocation.put(Goat.class, 140);
        maximumAnimalsInLocation.put(Sheep.class, 140);
        maximumAnimalsInLocation.put(Hog.class, 50);
        maximumAnimalsInLocation.put(Buffalo.class, 10);
        maximumAnimalsInLocation.put(Duck.class, 200);
        maximumAnimalsInLocation.put(Caterpillar.class, 1000);
        maximumAnimalsInLocation.put(Plant.class, 200);
    }

    // Начальное количество животных этого вида на одной клетке
    public final static Map<Class<? extends Creature>, Integer> initialAnimalsInLocation = new HashMap<>();

    static {
        initialAnimalsInLocation.put(Wolf.class, 30 / 2);
        initialAnimalsInLocation.put(Snake.class, 30 / 2);
        initialAnimalsInLocation.put(Fox.class, 30 / 2);
        initialAnimalsInLocation.put(Bear.class, 5 / 2);
        initialAnimalsInLocation.put(Eagle.class, 20 / 2);
        initialAnimalsInLocation.put(Horse.class, 20 / 2);
        initialAnimalsInLocation.put(Deer.class, 20 / 2);
        initialAnimalsInLocation.put(Rabbit.class, 150 / 2);
        initialAnimalsInLocation.put(Mouse.class, 500 / 2);
        initialAnimalsInLocation.put(Goat.class, 140 / 2);
        initialAnimalsInLocation.put(Sheep.class, 140 / 2);
        initialAnimalsInLocation.put(Hog.class, 50 / 2);
        initialAnimalsInLocation.put(Buffalo.class, 10 / 2);
        initialAnimalsInLocation.put(Duck.class, 200 / 2);
        initialAnimalsInLocation.put(Caterpillar.class, 1000 / 2);
        initialAnimalsInLocation.put(Plant.class, 200 / 2);
    }


    //    Скорость перемещения, не более чем, клеток за ход
    public final static Map<Class<? extends Creature>, Integer> speedOfAnimal = new HashMap<>();

    static {
        speedOfAnimal.put(Wolf.class, 3);
        speedOfAnimal.put(Snake.class, 1);
        speedOfAnimal.put(Fox.class, 2);
        speedOfAnimal.put(Bear.class, 2);
        speedOfAnimal.put(Eagle.class, 3);
        speedOfAnimal.put(Horse.class, 4);
        speedOfAnimal.put(Deer.class, 4);
        speedOfAnimal.put(Rabbit.class, 2);
        speedOfAnimal.put(Mouse.class, 1);
        speedOfAnimal.put(Goat.class, 3);
        speedOfAnimal.put(Sheep.class, 3);
        speedOfAnimal.put(Hog.class, 2);
        speedOfAnimal.put(Buffalo.class, 3);
        speedOfAnimal.put(Duck.class, 4);
        speedOfAnimal.put(Caterpillar.class, 0);
    }

    // Сколько килограммов пищи нужно животному для полного насыщения
    public final static Map<Class<? extends Creature>, Double> foodForFull = new HashMap<>();

    static {
        foodForFull.put(Wolf.class, 8.0);
        foodForFull.put(Snake.class, 3.0);
        foodForFull.put(Fox.class, 2.0);
        foodForFull.put(Bear.class, 80.0);
        foodForFull.put(Eagle.class, 1.0);
        foodForFull.put(Horse.class, 60.0);
        foodForFull.put(Deer.class, 50.0);
        foodForFull.put(Rabbit.class, 0.45);
        foodForFull.put(Mouse.class, 0.01);
        foodForFull.put(Goat.class, 10.0);
        foodForFull.put(Sheep.class, 15.0);
        foodForFull.put(Hog.class, 50.0);
        foodForFull.put(Buffalo.class, 100.0);
        foodForFull.put(Duck.class, 0.15);
        foodForFull.put(Caterpillar.class, 0.0);
    }

    // Вероятность быть съеденным волком
    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByWolf = new HashMap<>();

    static {
        chanceBeEatenByWolf.put(Wolf.class, 0);
        chanceBeEatenByWolf.put(Snake.class, 0);
        chanceBeEatenByWolf.put(Fox.class, 0);
        chanceBeEatenByWolf.put(Bear.class, 0);
        chanceBeEatenByWolf.put(Eagle.class, 0);
        chanceBeEatenByWolf.put(Horse.class, 10);
        chanceBeEatenByWolf.put(Deer.class, 15);
        chanceBeEatenByWolf.put(Rabbit.class, 60);
        chanceBeEatenByWolf.put(Mouse.class, 80);
        chanceBeEatenByWolf.put(Goat.class, 60);
        chanceBeEatenByWolf.put(Sheep.class, 70);
        chanceBeEatenByWolf.put(Hog.class, 15);
        chanceBeEatenByWolf.put(Buffalo.class, 10);
        chanceBeEatenByWolf.put(Duck.class, 40);
        chanceBeEatenByWolf.put(Caterpillar.class, 0);
        chanceBeEatenByWolf.put(Plant.class, 0);
    }

    // Вероятность быть съеденным удавом
    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenBySnake = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Fox.class, 15);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 20);
            put(Mouse.class, 40);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 10);
            put(Caterpillar.class, 0);
            put(Plant.class, 0);
        }
    };


    // Вероятность быть съеденным лисой
    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByFox = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 70);
            put(Mouse.class, 90);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 60);
            put(Caterpillar.class, 40);
            put(Plant.class, 0);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByBear = new HashMap<>() {

        {
            put(Wolf.class, 0);
            put(Snake.class, 80);
            put(Fox.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 40);
            put(Deer.class, 80);
            put(Rabbit.class, 80);
            put(Mouse.class, 90);
            put(Goat.class, 70);
            put(Sheep.class, 70);
            put(Hog.class, 50);
            put(Buffalo.class, 20);
            put(Duck.class, 10);
            put(Caterpillar.class, 0);
            put(Plant.class, 0);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByEagle = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 10);
            put(Bear.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 90);
            put(Mouse.class, 90);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 80);
            put(Caterpillar.class, 0);
            put(Plant.class, 0);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByHorse = new HashMap<>() {{
        put(Wolf.class, 0);
        put(Snake.class, 0);
        put(Fox.class, 0);
        put(Bear.class, 0);
        put(Eagle.class, 0);
        put(Deer.class, 0);
        put(Rabbit.class, 0);
        put(Mouse.class, 0);
        put(Goat.class, 0);
        put(Sheep.class, 0);
        put(Hog.class, 0);
        put(Buffalo.class, 0);
        put(Duck.class, 0);
        put(Caterpillar.class, 0);
        put(Plant.class, 100);
    }};

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByDeer = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 0);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByRabbit = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 0);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByMouse = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 90);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByGoat = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 0);
            put(Plant.class, 100);
        }
    };


    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenBySheep = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 0);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByHog = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 50);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 90);
            put(Plant.class, 100);
        }
    };


    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByBuffalo = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Duck.class, 0);
            put(Caterpillar.class, 0);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByDuck = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Caterpillar.class, 90);
            put(Plant.class, 100);
        }
    };

    public final static Map<Class<? extends Creature>, Integer> chanceBeEatenByCaterpillar = new HashMap<>() {
        {
            put(Wolf.class, 0);
            put(Snake.class, 0);
            put(Fox.class, 0);
            put(Bear.class, 0);
            put(Eagle.class, 0);
            put(Horse.class, 0);
            put(Deer.class, 0);
            put(Rabbit.class, 0);
            put(Mouse.class, 0);
            put(Goat.class, 0);
            put(Sheep.class, 0);
            put(Hog.class, 0);
            put(Buffalo.class, 0);
            put(Duck.class, 0);
            put(Plant.class, 100);
        }
    };

}
