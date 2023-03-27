package ru.liga.util;

public class ConsoleHelper {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    public static void printGreen(String text) {
        System.out.println(ANSI_GREEN + text + ANSI_RESET);
    }

    public static void printRed(String text) {
        System.out.println(ANSI_RED + text + ANSI_RESET);
    }

}
