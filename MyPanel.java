package org.example.view;

import org.example.controller.Controller;
import org.example.model.Model;

import javax.swing.*;
import java.awt.*;

public class MyPanel extends JPanel {
    private Controller controller;       // Ссылка на контроллер
    private TemperatureView temperatureView; // Объект для рисования температуры

    public MyPanel() {
        setBackground(Color.WHITE); // Устанавливаем белый фон
    }

    // Связываем с контроллером
    public void setController(Controller controller) {
        this.controller = controller;
        if (controller != null) {
            // Создаем объект для рисования с данными из модели
            this.temperatureView = new TemperatureView(controller.getModel());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {//автоматически для перерисовки содержимого панели
        // 1. Вызываем родительский метод (очищает фон, рисует границы)
        super.paintComponent(g);//super.paintComponent() очищает старое
        //paintComponent() - сам процесс рисования (вызывает Swing)

        // 2. Проверяем, что компоненты инициализированы
        if (temperatureView != null && controller != null) {
            // 3. Преобразуем Graphics в Graphics2D (более мощный API)
            Graphics2D g2 = (Graphics2D) g;

            // 4. Обновляем данные в представлении из модели
            temperatureView.updateFromModel(controller.getModel());

            // 5. Рисуем температуру
            temperatureView.draw(g2, getWidth(), getHeight());
        }
    }

    // Метод для принудительного обновления
    public void updateView() {
        repaint(); // Вызывает paintComponent() асинхронно, repaint() - запрос на перерисовку (вызываем мы)
    }
}