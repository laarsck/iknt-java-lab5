package ru.ars.utilit;

import java.io.*;
import java.util.*;

public class CreamAnalyzer {

    public static Map<Integer, Integer> analyze(File file) throws IOException {
        Map<Integer, Integer> minPrice = new HashMap<>();
        Map<Integer, Integer> count = new HashMap<>();

        try (BufferedReader lines = new BufferedReader(new FileReader(file))) {
            int n = Integer.parseInt(lines.readLine().trim());

            for (int i = 0; i < n; i++) {
                String[] line = lines.readLine().split(" ");
                int fat = Integer.parseInt(line[2]);
                int price = Integer.parseInt(line[3]);

                if (!minPrice.containsKey(fat) || price < minPrice.get(fat)) {
                    minPrice.put(fat, price);
                    count.put(fat, 1);
                } else if (price == minPrice.get(fat)) {
                    count.put(fat, count.get(fat) + 1);
                }
            }
        }
        return count;
    }
}
