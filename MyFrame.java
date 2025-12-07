package org.example.view;

import org.example.controller.Controller;

import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {
    private MyPanel myPanel; // Панель с содержимым

    public MyFrame(MyPanel myPanel, Controller controller) {
        this.myPanel = myPanel;

        setTitle("Управление газовой горелкой"); // Заголовок окна
        setLayout(new BorderLayout());           // Менеджер компоновки
        //BorderLayout - делит окно на 5 зон: NORTH, SOUTH, EAST, WEST, CENTER

        add(myPanel, BorderLayout.CENTER);       // Панель в центр

        // Настройки окна
        setSize(400, 500);                      // Ширина x Высота
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Закрыть → выход
        setLocationRelativeTo(null);             // Центрировать на экране
        setVisible(true);                        // Показать окно
    }
}
