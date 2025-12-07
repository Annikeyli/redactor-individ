package org.example.state;

public enum TemperatureRange {
    MINIMUM(18.0, "Минимальная"),
    MAXIMUM(24.0, "Максимальная"),
    TURN_ON(20.0, "Порог включения"),
    TURN_OFF(22.0, "Порог выключения");

    private final double value;         // Числовое значение
    private final String description;   // Описание

    TemperatureRange(double value, String description) {
        this.value = value;
        this.description = description;
    }

    public double getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }

    public static double getMinTemperature() {//статические методы - чтобы не запоминать имена констант
        return MINIMUM.getValue();      // Возвращает 18.0
    }

    public static double getMaxTemperature() {
        return MAXIMUM.getValue();      // Возвращает 24.0
    }

    public static double getTurnOnThreshold() {
        return TURN_ON.getValue();      // Возвращает 20.0
    }

    public static double getTurnOffThreshold() {
        return TURN_OFF.getValue();     // Возвращает 22.0
    }
}
