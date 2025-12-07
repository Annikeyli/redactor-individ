package org.example.state;

public enum TemperatureRate {
    HEATING(0.15, "Скорость нагрева"),
    COOLING(-0.1, "Скорость охлаждения"),
    RANDOM_FACTOR(0.05, "Случайные колебания");

    private final double value;
    private final String description;

    TemperatureRate(double value, String description) {
        this.value = value;
        this.description = description;
    }

    public double getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }

    public static double getHeatingRate() {
        return HEATING.getValue();      // 0.15
    }

    public static double getCoolingRate() {
        return COOLING.getValue();      // -0.1
    }

    public static double getRandomFactor() {
        return RANDOM_FACTOR.getValue(); // 0.05
    }

    public static double calculateChange(boolean isHeating) {
        // Базовое изменение: нагрев или охлаждение
        double baseRate = isHeating ? getHeatingRate() : getCoolingRate();

        // Случайные колебания: от -0.05 до +0.05, Math.random() возвращает случайное число 0.0 ≤ n < 1.0
        double randomFactor = (Math.random() * 2 * getRandomFactor()) - getRandomFactor(); //(случайное * 2 * 0.05) - 0.05 = от -0.05 до +0.05

        // Итоговое изменение = база + случайность
        return baseRate + randomFactor;
    }
}
