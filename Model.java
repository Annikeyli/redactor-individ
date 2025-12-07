package org.example.model;

import org.example.state.BurnerState;
import org.example.state.TemperatureRate;
import org.example.state.TemperatureRange;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private double currentTemperature; // Текущая температура
    private BurnerState burnerState;   // Текущее состояние горелки
    private List<TemperatureObserver> observers; // Список наблюдателей

    public Model() {//инициализирует начальные значения
        this.currentTemperature = 21.0;    // Начальная температура
        this.burnerState = BurnerState.OFF; // Начинаем с выключенной
        this.observers = new ArrayList<>(); // Пустой список наблюдателей
        updateBurnerState();               // Проверяем начальное состояние
    }

    public void updateTemperature() {
        // Получаем изменение температуры
        double change = TemperatureRate.calculateChange(burnerState.isHeating());

        // Новая температура = старая + изменение
        double newTemperature = currentTemperature + change;

        // Ограничиваем в диапазоне 18-24°C
        newTemperature = Math.max(
                TemperatureRange.getMinTemperature(),
                Math.min(TemperatureRange.getMaxTemperature(), newTemperature)
        );

        // Устанавливаем новую температуру
        setTemperature(newTemperature);
    }

    public void setTemperature(double temperature) {
        this.currentTemperature = temperature; // Сохраняем новую температуру
        updateBurnerState();                   // Проверяем нужно ли менять горелку
        notifyObservers();                     // Уведомляем всех наблюдателей
    }

    private void updateBurnerState() {
        // Определяем новое состояние по температуре
        BurnerState newState = BurnerState.fromTemperature(
                currentTemperature,
                TemperatureRange.getTurnOnThreshold(), // 20.0
                TemperatureRange.getTurnOffThreshold() // 22.0
        );

        // Если состояние должно измениться
        if (newState != null && newState != burnerState) {
            burnerState = newState; // Меняем состояние

            // Выводим в консоль для отладки
            System.out.println("Горелка " + burnerState.getDisplayName() +
                    " при температуре: " +
                    String.format("%.2f", currentTemperature) + "°C");
        }
    }
    // Геттеры для получения данных
    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public boolean isBurnerOn() {
        return burnerState == BurnerState.ON;
    }

    public BurnerState getBurnerState() {
        return burnerState;
    }

    public double getMinTemperature() {
        return TemperatureRange.getMinTemperature();
    }

    public double getMaxTemperature() {
        return TemperatureRange.getMaxTemperature();
    }

    public double getTurnOnThreshold() {
        return TemperatureRange.getTurnOnThreshold();
    }

    public double getTurnOffThreshold() {
        return TemperatureRange.getTurnOffThreshold();
    }

    // Наблюдатель
    public interface TemperatureObserver {
        void temperatureUpdated(); // Метод, который вызовется при изменении
    }

    // Регистрация наблюдателей
    public void addObserver(TemperatureObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(TemperatureObserver observer) {
        observers.remove(observer);
    }

    // Уведомление всех наблюдателей
    private void notifyObservers() {
        for (TemperatureObserver observer : observers) {
            observer.temperatureUpdated(); // Вызываем у каждого
        }
    }
}
