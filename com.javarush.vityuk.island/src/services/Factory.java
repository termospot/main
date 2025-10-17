package services;

import configuration.CreatureType;
import entity.creature.Creature;
import entity.creature.animal.Animal;
import entity.creature.plant.Plant;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static configuration.Settings.*;

public class Factory {

    public Creature createCreature(CreatureType creatureType, int x, int y) throws NoSuchMethodException {
        Creature creature;
        Class<? extends Creature> aClass = classesMap.get(creatureType);
        Constructor<?> constructor;

        if (!aClass.equals(Plant.class)) {
            constructor = aClass.getConstructor(double.class, int.class, double.class, int.class, int.class);
            try {
                creature = (Animal) constructor.newInstance(weight.get(aClass), speedOfAnimal.get(aClass), foodForFull.get(aClass), x, y);
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } else {
            constructor = aClass.getConstructor(double.class);
            try {
                creature = (Plant) constructor.newInstance(weight.get(aClass));
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }

        return creature;
    }
}

