package org.example.state;

import java.awt.*;

public enum BurnerState {
    ON("ВКЛЮЧЕНА", Color.RED, true),    // Константа ВКЛ
    OFF("ВЫКЛЮЧЕНА", Color.BLUE, false); // Константа ВЫКЛ

    private final String displayName;     // Название для отображения
    private final Color indicatorColor;   // Цвет индикации
    private final boolean isHeating;      // Нагревается ли?

    BurnerState(String displayName, Color indicatorColor, boolean isHeating) {
        this.displayName = displayName;
        this.indicatorColor = indicatorColor;
        this.isHeating = isHeating;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Color getIndicatorColor() {
        return indicatorColor;
    }

    public boolean isHeating() {
        return isHeating;
    }

    public static BurnerState fromTemperature(double temperature, double turnOnThreshold, double turnOffThreshold) {//определяет состояние по температуре
        if (temperature <= turnOnThreshold) {
            return ON;           // Если ≤20°C → ВКЛ
        } else if (temperature >= turnOffThreshold) {
            return OFF;          // Если ≥22°C → ВЫКЛ
        }
        return null;             // В промежутке 20-22°C → не меняем состояние
    }
}