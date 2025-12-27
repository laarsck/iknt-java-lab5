package ru.ars.fraction;

public class FractionCach extends Fraction implements IFraction {
    private Double cachedValue;

    public FractionCach(int numerator, int denominator) {
        super(numerator, denominator);
    }

    @Override
    public double getDoubleValue() {
        if (cachedValue == null) {
            cachedValue = (double) numerator / denominator;
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        this.numerator = numerator;
        cachedValue = null;
    }

    @Override
    public void setDenominator(int denominator) {
        if (denominator <= 0)
            throw new IllegalArgumentException("Ошибка: знаменатель должен быть >0");
        this.denominator = denominator;
        cachedValue = null;
    }
}