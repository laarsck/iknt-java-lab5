package ru.ars.cat;

import java.util.List;

public class MeowProcess {
    public static void makeAllMeow(Meowable... meowables) {
        if (meowables == null) return;
        for (Meowable m : meowables) {
            m.meow();
        }
    }
}
