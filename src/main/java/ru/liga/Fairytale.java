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
    private static final String TRY_AGAIN_TEXT = "Будем искать дальше...";
    private static final String INTRODUCTION_TEXT = """
             Баба-яга накормила его, напоила, выпарила в бане.
             Тогда царевич рассказал ей, что ищет свою жену - Василису Премудрую.
             - А, знаю! - сказала Баба-яга, -Она теперь у Кощея Бессмертного.
             Трудно ее достать, нелегко с Кощеем сладить.
             Ну уж так и быть, скажу я тебе, где спрятана смерть Кощеева.
             Смерть его на конце иглы, та игла в яйце, то яйцо в утке, та утка в зайце, тот заяц в сундуке, а сундук стоит на высоком дубу и тот дуб Кощей, как свой глаз, бережет.
            """;
    private static final long SEARCH_DELAY_MS = 1000;

    @SneakyThrows
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        System.out.println(INTRODUCTION_TEXT);

        for (Island island : ISLANDS) {

            System.out.println();
            Thread.sleep(SEARCH_DELAY_MS);

            findKoscheyDeath(island).ifPresentOrElse(
                    System.out::println,
                    Fairytale::printTryAgain
            );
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
        System.out.println(TRY_AGAIN_TEXT);
    }

}