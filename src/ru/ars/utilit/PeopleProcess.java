package ru.ars.utilit;

import java.io.*;
import java.util.*;
import java.util.stream.*;

public class PeopleProcess {

    public static Map<Integer, List<String>> process(File file) throws IOException {
        return new BufferedReader(new FileReader(file))
                .lines()
                .map(s -> s.split(":"))
                .filter(p -> p.length == 2)
                .collect(Collectors.groupingBy(
                        p -> Integer.parseInt(p[1]),
                        Collectors.mapping(
                                p -> capitalize(p[0].toLowerCase()),
                                Collectors.toList()
                        )
                ));
    }

    private static String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
