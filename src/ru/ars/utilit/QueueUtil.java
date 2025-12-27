package ru.ars.utilit;

import java.util.*;

public class QueueUtil {
    public static <T> boolean hasEqualNeighbors(Queue<T> queue) {
        if (queue == null || queue.isEmpty()) { return false; }

        if (queue.size() == 1) {
            T elem = queue.peek();
            return elem.equals(elem);
        }

        Queue<T> list = new LinkedList<>(queue);
        T prev = list.poll();
        T first = prev;

        while (!list.isEmpty()) {
            T current = list.poll();
            if (prev.equals(current)) {
                return true;
            }
            prev = current;
        }
        return prev.equals(first);
    }
}
