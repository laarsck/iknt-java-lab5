package ru.ars.main;

import ru.ars.utilit.*;
import ru.ars.fraction.*;
import ru.ars.cat.*;
import ru.ars.points.*;

import java.util.*;
import java.io.IOException;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        boolean continueProgram = true;
        while (continueProgram) {
            System.out.println("\nНомер - задание");
            System.out.println("1 - 1.1");
            System.out.println("2 - 2.1");
            System.out.println("3 - 3.6");
            System.out.println("4 - 4.5");
            System.out.println("5 - 5.9");
            System.out.println("6 - 6.3");
            System.out.println("7 - 7.1");
            System.out.println("8 - 7.2");
            System.out.println("0 - завершение");

            int choice = InputValidator.readIntInRange("Выберите номер от 0 до 8: ", 0, 8);

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    task3();
                    break;
                case 4:
                    task4();
                    break;
                case 5:
                    task5();
                    break;
                case 6:
                    task6();
                    break;
                case 7:
                    task7_1();
                    break;
                case 8:
                    task7_2();
                    break;
                case 0:
                    continueProgram = false;
                    System.out.println("Программа завершена");
                    break;
            }
        }
    }

    private static void task1() {
        System.out.println("Задание 1.1");
        int numerator = InputValidator.readInt("Введите числитель: ");
        int denominator = InputValidator.readInt("Введите знаменатель: ");
        FractionCach fraction = new FractionCach(numerator, denominator);
        System.out.println("Ваша дробь: " + fraction);
        System.out.println("Преобразование: " + fraction.getDoubleValue());

    }

    private static void task2() {
        System.out.println("\nЗадание 2.1");
        String catName = InputValidator.readNonEmptyString("Введите имя кота: ");
        Cat cat = new Cat(catName);
        int count = InputValidator.readInt("Сколько раз кот должен мяукнуть: ");

        Meowable[] catArray = new Meowable[count];
        Arrays.fill(catArray, cat);
        MeowProcess.makeAllMeow(catArray);

        System.out.println(cat + " мяукнул " + cat.getMeowCount() + " раз.");
    }

    private static void task3() {
        System.out.println("\nЗадание 3.6");
        int size = InputValidator.readInt("Укажите размер списка: ");
        List<String> stringList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            stringList.add(InputValidator.readNonEmptyString(""));
        }
        System.out.println(ListUtil.removeConsecutiveDuplicates(stringList));
    }

    private static void task4() {
        System.out.println("\nЗадание 4.5");
        try {
            File file4 = new File("milk.txt");
            Map<Integer, Integer> result =
                    CreamAnalyzer.analyze(file4);

            System.out.println("Результат выполнения: " +
                    result.getOrDefault(15, 0) + " " +
                            result.getOrDefault(20, 0) + " " +
                            result.getOrDefault(25, 0)
            );

        } catch (IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }

    }
    private static void task5() {
        System.out.println("\nЗадание 5.9");
        try {
            File file5 = new File("set.txt");
            Set<Character> digits = DigitSet.findDigits(file5);

            System.out.print("Цифры, встречающиеся в тексте: ");
            if (digits.isEmpty()) {
                System.out.println("нет");
            } else {
                for (char d : digits) {
                    System.out.print(d + " ");
                }
                System.out.println();
            }

        } catch (IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }

    }
    private static void task6() {
        System.out.println("\nЗадание 6.3");
        int size = InputValidator.readInt("Укажите размер очереди: ");
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            q.add(InputValidator.readInt(""));
        }
        System.out.println("Результат выполнения: " + QueueUtil.hasEqualNeighbors(q));
    }
    private static void task7_1() {
        System.out.println("\nЗадание 7.1");
        int size = InputValidator.readInt("Укажите количество точек: ");
        List<Point> points = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            System.out.print((i + 1) + " точка\n");
            int x = InputValidator.readInt("X: ");
            int y = InputValidator.readInt("Y: ");
            points.add(new Point(x, y));
        }
        System.out.println(PointProcess.process(points));
    }
    private static void task7_2() {
        System.out.println("\nЗадание 7.2");
        try {
            File file7 = new File("people.txt");
            System.out.println("Результат выполнения: \n" + PeopleProcess.process(file7));

        } catch (IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }

    }
}
