package com.container;

/**
 * Демонстрационный класс для тестирования функциональности контейнера ObjectContainer.
 * Содержит примеры использования основных методов контейнера.
 * 
 * @author Матвеев Антон
 * @version 1.0
 * @see ObjectContainer
 */
public class Main {
    
    /**
     * Основной метод демонстрации работы контейнера.
     * Показывает добавление, вставку, получение, поиск и удаление элементов.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        System.out.println("=== Тестирование контейнера ObjectContainer ===");
        
        // Инициализация контейнера
        ObjectContainer container = new ObjectContainer();

        // Демонстрация добавления разнотипных элементов
        container.add("Текстовая строка");
        container.add(42);
        container.add(2.718);
        container.add(true);

        // Вставка элемента по конкретному индексу
        container.add(2, "Вставленный элемент");

        // Получение и приведение типов элементов
        String firstElement = (String) container.get(0);
        Integer numericElement = (Integer) container.get(1);
        Object thirdElement = container.get(3);
        
        System.out.println("Элемент 0: " + firstElement);
        System.out.println("Элемент 1: " + numericElement);
        System.out.println("Элемент 3: " + thirdElement);

        // Проверка наличия элементов в контейнере
        boolean containsNumber = container.contains(42);
        boolean containsString = container.contains("Несуществующий");
        
        System.out.println("Содержит число 42: " + containsNumber);
        System.out.println("Содержит 'Несуществующий': " + containsString);

        // Вывод полного содержимого контейнера
        System.out.println("\nПолное содержимое контейнера:");
        for (int i = 0; i < container.size(); i++) {
            Object currentElement = container.get(i);
            System.out.println("Индекс " + i + ": " + currentElement);
        }

        // Демонстрация удаления элементов различными способами
        System.out.println("\nВыполнение операций удаления...");
        
        // Удаление по индексу
        container.remove(0);
        // Удаление по значению
        container.remove("Вставленный элемент");
        
        // Вывод содержимого после удаления
        System.out.println("Содержимое после удаления:");
        for (int i = 0; i < container.size(); i++) {
            Object currentElement = container.get(i);
            System.out.println("Индекс " + i + ": " + currentElement);
        }

        // Дополнительная информация о состоянии контейнера
        System.out.println("\nИтоговая статистика:");
        System.out.println("Размер контейнера: " + container.size());
        System.out.println("Контейнер пуст: " + container.isEmpty());
    }
}