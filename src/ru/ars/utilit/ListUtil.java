package ru.ars.utilit;

import java.util.*;

public class ListUtil {
    public static <T> List<T> removeConsecutiveDuplicates(List<T> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>();
        }

        List<T> result = new ArrayList<>();
        T prev = null;

        for (T item : list) {
            if (!item.equals(prev)) {
                result.add(item);
                prev = item;
            }
        }
        return result;
    }
}
