package ru.liga.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Optional;

import static ru.liga.util.ConsoleHelper.printGreen;
import static ru.liga.util.ConsoleHelper.printRed;

@AllArgsConstructor
@NoArgsConstructor
public class Island {
    private Oak oak;

    public Oak getOak() {
        Optional.ofNullable(oak)
                .ifPresentOrElse(x -> printGreen("Дуб нашли.. "), () -> printRed("Нет никакого дуба на этом острове"));
        return oak;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    public static class Oak {
        private Chest chest;

        public Chest getChest() {
            Optional.ofNullable(chest)
                    .ifPresentOrElse(x -> printGreen("Под ним сундук.. "), () -> printRed("Сундука под дубом не оказалось.."));
            return chest;
        }

        @AllArgsConstructor
        @NoArgsConstructor
        public static class Chest {
            private Hare hare;

            public Hare getHare() {
                Optional.ofNullable(hare)
                        .ifPresentOrElse(x -> printGreen("Опа! А вот и заяц.. "), () -> printRed("Всего лишь пара монет.."));
                return hare;
            }

            @AllArgsConstructor
            @NoArgsConstructor
            public static class Hare {
                private Duck duck;

                public Duck getDuck() {
                    Optional.ofNullable(duck)
                            .ifPresentOrElse(x -> printGreen("КРЯ (кролики это не только ценный мех, но иногда и утки).. "), () -> printRed("В зайце ничего не было, но зато вкусный ужин"));
                    return duck;
                }

                @AllArgsConstructor
                @NoArgsConstructor
                public static class Duck {
                    private Egg egg;

                    public Egg getEgg() {
                        Optional.ofNullable(egg)
                                .ifPresentOrElse(x -> printGreen("Не золотое, но внутри как будто что-то есть.. "), () -> printRed("Может ну её эту Василису?.."));
                        return egg;
                    }

                    @AllArgsConstructor
                    @NoArgsConstructor
                    public static class Egg {
                        private Needle needle;

                        public Needle getNeedle() {
                            Optional.ofNullable(needle)
                                    .ifPresentOrElse(x -> printGreen("Надеюсь это от того Кощея.. "), () -> printRed("Может есть нормальные Василисы, для которых не нужно искать всякие иголки в яйцах?"));
                            return needle;
                        }

                        @AllArgsConstructor
                        @NoArgsConstructor
                        public static class Needle {
                            private Death death;

                            public Death getDeath() {
                                Optional.ofNullable(death)
                                        .ifPresentOrElse(x -> printGreen("Точно его! Пойду покажу Василисе.. "), () -> printRed("Блин, не тот кощей.."));
                                return death;
                            }

                            @NoArgsConstructor
                            public static class Death {
                                public String toString() {
                                    return """
                                            Quest Completed!
                                            Reward:
                                                - 50 exp
                                                - Василиса
                                                - Пир на весь мир
                                                - Жить долго и счастливо (помня всех зайцев и уток)
                                            """;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}








