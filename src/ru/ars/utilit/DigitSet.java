package ru.ars.utilit;

import java.io.*;
import java.util.*;

public class DigitSet {
    public static Set<Character> findDigits(File file) throws IOException {
        Set<Character> digits = new TreeSet<>();

        try (Reader r = new FileReader(file)) {
            int c;
            while ((c = r.read()) != -1) {
                if (Character.isDigit(c))
                    digits.add((char) c);
            }
        }
        return digits;
    }
}