package ru.liga.repository;

import ru.liga.domain.Island;
import ru.liga.domain.Island.Oak;
import ru.liga.domain.Island.Oak.Chest;
import ru.liga.domain.Island.Oak.Chest.Hare;
import ru.liga.domain.Island.Oak.Chest.Hare.Duck;
import ru.liga.domain.Island.Oak.Chest.Hare.Duck.Egg;
import ru.liga.domain.Island.Oak.Chest.Hare.Duck.Egg.Needle;
import ru.liga.domain.Island.Oak.Chest.Hare.Duck.Egg.Needle.Death;

import java.util.List;

public class IslandRepository {

    public List<Island> findAll() {
        return List.of(
                new Island(new Oak()),
                new Island(new Oak(new Chest())),
                new Island(new Oak(new Chest(new Hare(new Duck(new Egg(new Needle())))))),
                new Island(),
                new Island(new Oak(new Chest(new Hare(new Duck(new Egg()))))),
                new Island(new Oak(new Chest(new Hare(new Duck())))),
                new Island(new Oak(new Chest(new Hare()))),
                new Island(new Oak(new Chest(new Hare(new Duck(new Egg()))))),
                new Island(new Oak(new Chest(new Hare(new Duck(new Egg(new Needle(new Death())))))))
        );
    }
}
