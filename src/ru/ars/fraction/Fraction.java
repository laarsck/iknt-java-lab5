package ru.ars.fraction;

import java.util.Objects;

public class Fraction {
    protected int numerator;
    protected int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator <= 0)
            throw new IllegalArgumentException("Ошибка: знаменатель должен быть >0");
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }

    @Override
    public String toString() { return numerator + "/" + denominator; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fraction)) return false;
        Fraction f = (Fraction) o;
        return numerator == f.numerator && denominator == f.denominator;
    }

    @Override
    public int hashCode() { return Objects.hash(numerator, denominator); }
}
