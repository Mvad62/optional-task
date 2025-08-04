package ru.liga;

import lombok.SneakyThrows;
import ru.liga.domain.Island;
import ru.liga.repository.IslandRepository;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

/**
 * Created by dzharkov on 10.03.2020.
 */

public class Fairytale {

    public static List<Island> ISLANDS = new IslandRepository().findAll();

    @SneakyThrows
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("""
                 Баба-яга накормила его, напоила, выпарила в бане.
                 Тогда царевич рассказал ей, что ищет свою жену - Василису Премудрую.
                 - А, знаю! - сказала Баба-яга, -Она теперь у Кощея Бессмертного.
                 Трудно ее достать, нелегко с Кощеем сладить.
                 Ну уж так и быть, скажу я тебе, где спрятана смерть Кощеева.
                 Смерть его на конце иглы, та игла в яйце, то яйцо в утке, та утка в зайце, тот заяц в сундуке, а сундук стоит на высоком дубу и тот дуб Кощей, как свой глаз, бережет.
                """);

        for (Island island : ISLANDS) {

            System.out.println();
            Thread.sleep(1000);

            if(findKoscheyDeath(island).isPresent()) {
                System.out.println(island.getOak().getChest().getHare().getDuck().getEgg().getNeedle().getDeath().toString());
            }
            else {
                printTryAgain();
            }
        }
    }

    private static Optional<Island.Oak.Chest.Hare.Duck.Egg.Needle.Death> findKoscheyDeath(Island island) {
        return Optional.ofNullable(island)
                .map(Island::getOak)
                .map(Island.Oak::getChest)
                .map(Island.Oak.Chest::getHare)
                .map(Island.Oak.Chest.Hare::getDuck)
                .map(Island.Oak.Chest.Hare.Duck::getEgg)
                .map(Island.Oak.Chest.Hare.Duck.Egg::getNeedle)
                .map(Island.Oak.Chest.Hare.Duck.Egg.Needle::getDeath);
    }

    private static void printTryAgain() {
        System.out.println("Будем искать дальше...");
    }

}