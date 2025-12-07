package org.example.controller;

import org.example.model.Model;
import org.example.state.UpdateInterval;
import org.example.view.MyFrame;
import org.example.view.MyPanel;

import javax.swing.*;

public class Controller implements Model.TemperatureObserver {
    private Model model;      // Модель данных
    private MyPanel view;     // Панель отображения
    private MyFrame frame;    // Главное окно
    private Timer updateTimer; // Таймер для обновлений

    public Controller() {
        // Создаем компоненты
        this.model = new Model();
        this.view = new MyPanel();
        view.setController(this); // Связываем панель с контроллером

        // Регистрируем контроллер как наблюдателя модели
        model.addObserver(this);

        // Создаем окно
        frame = new MyFrame(view, this);

        // Запускаем таймер обновлений
        startTemperatureUpdates();
    }

    public Model getModel() {
        return model;
    }

    private void startTemperatureUpdates() {
        // Создаем таймер с интервалом из enum
        updateTimer = new Timer(UpdateInterval.getTemperatureUpdateInterval(), e -> {//e -> model.updateTemperature() - лямбда-выражение, вызывается каждые 500 мс
                    // Каждые 500 мс вызываем обновление температуры
                    model.updateTemperature();
                });
        updateTimer.start(); // Запускаем таймер
    }

    @Override
    public void temperatureUpdated() {
        // Когда модель меняется, обновляем интерфейс
        SwingUtilities.invokeLater(() -> {//SwingUtilities.invokeLater() - гарантирует выполнение в потоке GUI
            view.updateView(); // Вызываем repaint() в потоке GUI
        });
    }

    public void dispose() {
        // Очистка ресурсов при закрытии
        if (updateTimer != null) {
            updateTimer.stop(); // Останавливаем таймер
        }
        if (frame != null) {
            frame.dispose();    // Закрываем окно
        }
    }
}