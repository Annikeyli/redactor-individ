package org.example.view;

import org.example.state.BurnerState;
import org.example.model.Model;

import java.awt.*;

public class TemperatureView {
    private double temperature;    // Температура для отрисовки
    private BurnerState burnerState; // Состояние для отрисовки
    private double minTemp;        // Минимальная температура
    private double maxTemp;        // Максимальная температура

    public TemperatureView(Model model) {
        updateFromModel(model);// Инициализируем данные из модели
    }

    public void updateFromModel(Model model) {//копирует данные из модели в представление
        this.temperature = model.getCurrentTemperature();
        this.burnerState = model.getBurnerState();
        this.minTemp = model.getMinTemperature();
        this.maxTemp = model.getMaxTemperature();
    }

    public void draw(Graphics2D g2, int width, int height) {
        drawBackground(g2, width, height);        // 1. Фон
        drawTemperatureBar(g2, width, height);    // 2. Столбик
        drawTemperatureScale(g2, width, height);  // 3. Шкала
        drawTemperatureInfo(g2, width, height);   // 4. Текст
    }

    private void drawBackground(Graphics2D g2, int width, int height) {//рисует залитый прямоугольник
        g2.setColor(Color.WHITE);                 // Белый цвет
        g2.fillRect(0, 0, width, height);         // Заливаем всю панель

        // Серый фон для области столбика
        g2.setColor(new Color(230, 230, 230));    // Светло-серый
        g2.fillRect(width/2 - 60, 80, 120, height - 130);
    }

    private void drawTemperatureBar(Graphics2D g2, int width, int height) {
        // Вычисляем высоту столбика
        double tempRange = maxTemp - minTemp;                // 24-18=6°
        double normalizedTemp = (temperature - minTemp) / tempRange;//normalizedTemp - от 0.0 (18°C) до 1.0 (24°C)
        // Например: (21-18)/6=0.5 → 50% высоты

        int barHeight = (int)(normalizedTemp * (height - 180));

        // Размеры и положение столбика
        int barWidth = 100;
        int barX = width/2 - barWidth/2;   // Центрируем по горизонтали
        int barY = height - 80 - barHeight; // Снизу вверх

        // Цвет из состояния горелки
        Color barColor = burnerState.getIndicatorColor(); // RED или BLUE

        // Рисуем столбик
        g2.setColor(barColor);
        g2.fillRect(barX, barY, barWidth, barHeight);

        // Рамка вокруг столбика
        g2.setColor(Color.BLACK);
        g2.drawRect(barX, barY, barWidth, barHeight);
    }

    private void drawTemperatureScale(Graphics2D g2, int width, int height) {
        int scaleX = width/2 - 70;      // Позиция шкалы слева от столбика
        int scaleY = 80;                // Верх шкалы
        int scaleHeight = height - 180; // Высота шкалы height - 180 - доступная высота (минус отступы)

        // Вертикальная линия шкалы
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2)); // Толщина линии 2px
        g2.drawLine(scaleX, scaleY, scaleX, scaleY + scaleHeight);

        // Шрифт для цифр
        Font font = new Font("Arial", Font.PLAIN, 12);
        g2.setFont(font);

        // Рисуем метки (18, 19, 20, 21, 22, 23, 24°C)
        for (int i = 0; i <= 6; i++) {
            double temp = minTemp + i; // 18 + i сколько градусов от минимума

            // Позиция метки на шкале
            int y = scaleY + scaleHeight -
                    (int)((temp - minTemp) * scaleHeight / (maxTemp - minTemp));

            // Короткая горизонтальная черточка
            g2.drawLine(scaleX - 5, y, scaleX, y);

            // Подпись температуры
            String label = String.format("%.0f°", temp);
            g2.drawString(label, scaleX - 30, y + 5);
        }
    }

    private void drawTemperatureInfo(Graphics2D g2, int width, int height) {
        drawCurrentTemperature(g2, width);   // Температура сверху
        drawBurnerState(g2, width, height);  // Состояние снизу
    }

    private void drawCurrentTemperature(Graphics2D g2, int width) {
        Font tempFont = new Font("Arial", Font.BOLD, 24);
        g2.setFont(tempFont);
        g2.setColor(Color.BLACK);

        // Форматируем с одним знаком после запятой
        String tempText = String.format("Температура: %.1f°C", temperature);

        // Центрируем текст
        int tempWidth = g2.getFontMetrics().stringWidth(tempText);
        g2.drawString(tempText, (width - tempWidth) / 2, 40);
    }

    private void drawBurnerState(Graphics2D g2, int width, int height) {
        Font stateFont = new Font("Arial", Font.BOLD, 20);
        g2.setFont(stateFont);

        // Цвет текста = цвет состояния
        g2.setColor(burnerState.getIndicatorColor());

        String stateText = "Горелка: " + burnerState.getDisplayName();

        // Центрируем текст
        int stateWidth = g2.getFontMetrics().stringWidth(stateText);//getFontMetrics().stringWidth(text) ширина текста в пикселях
        g2.drawString(stateText, (width - stateWidth) / 2, height - 20);//(width - textWidth) / 2 - позиция для центрирования
    }
}
