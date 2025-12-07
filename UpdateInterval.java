package org.example.state;

public enum UpdateInterval {
    TEMPERATURE_UPDATE(500, "Обновление температуры"), // 500 мс = 0.5 сек
    UI_REFRESH(16, "Обновление интерфейса");          // 16 мс ≈ 60 FPS

    private final int milliseconds;   // Значение в миллисекундах
    private final String description; // Описание

    UpdateInterval(int milliseconds, String description) {
        this.milliseconds = milliseconds;
        this.description = description;
    }

    public int getMilliseconds() { return milliseconds; }
    public String getDescription() { return description; }

    public static int getTemperatureUpdateInterval() {
        return TEMPERATURE_UPDATE.getMilliseconds();  // 500
    }

    public static int getUIRefreshInterval() {
        return UI_REFRESH.getMilliseconds();          // 16
    }
}