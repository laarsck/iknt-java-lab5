package ru.ars.utilit;

import ru.ars.points.*;
import java.util.*;

public class PointProcess {
    public static Polyline process(List<Point> points) {
        List<Point> result = points.stream()
                .distinct()
                .sorted(Comparator.comparingDouble(Point::getX))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .toList();

        return new Polyline(result);
    }
}
