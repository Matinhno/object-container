package com.container;

import com.container.exceptions.ContainerException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Комплексные модульные тесты для класса ObjectContainer.
 * Проверяет корректность работы всех публичных методов и граничных случаев.
 * 
 * @author Матвеев Антон
 * @version 1.0
 * @see ObjectContainer
 */
class ObjectContainerTest {
    
    /**
     * Экземпляр тестируемого контейнера, пересоздаваемый перед каждым тестом
     */
    private ObjectContainer container;
    
    /**
     * Подготовка тестового окружения перед выполнением каждого теста.
     * Создает новый экземпляр контейнера для обеспечения изоляции тестов.
     */
    @BeforeEach
    void initializeTestEnvironment() {
        container = new ObjectContainer();
    }
    
    /**
     * Тестирование базового конструктора по умолчанию.
     * Проверяет инициализацию контейнера с нулевым размером и пустым состоянием.
     */
    @Test
    @DisplayName("Создание контейнера конструктором по умолчанию")
    void testDefaultConstructorInitialization() {
        assertNotNull(container, "Контейнер должен быть успешно создан");
        assertEquals(0, container.size(), "Размер нового контейнера должен быть 0");
        assertTrue(container.isEmpty(), "Новый контейнер должен быть пустым");
    }
    
    /**
     * Тестирование конструктора с заданной начальной емкостью.
     * Проверяет корректное создание контейнера с пользовательской емкостью.
     */
    @Test
    @DisplayName("Создание контейнера с указанной емкостью")
    void testConstructorWithCustomCapacity() {
        final int customCapacity = 20;
        ObjectContainer customContainer = new ObjectContainer(customCapacity);
        
        assertEquals(0, customContainer.size(), 
            "Размер нового контейнера с пользовательской емкостью должен быть 0");
        assertTrue(customContainer.isEmpty(), 
            "Новый контейнер с пользовательской емкостью должен быть пустым");
    }
    
    /**
     * Тестирование конструктора с некорректными значениями емкости.
     * Проверяет генерацию исключений при попытке создания контейнера с недопустимой емкостью.
     */
    @Test
    @DisplayName("Обработка недопустимой емкости при создании контейнера")
    void testConstructorWithInvalidCapacityThrowsException() {
        assertThrows(ContainerException.class, () -> new ObjectContainer(0),
            "Должно быть выброшено исключение при емкости равной 0");
        
        assertThrows(ContainerException.class, () -> new ObjectContainer(-10),
            "Должно быть выброшено исключение при отрицательной емкости");
    }
    
    /**
     * Тестирование добавления элементов различных типов данных.
     * Проверяет корректное обновление размера и состояния контейнера.
     */
    @Test
    @DisplayName("Добавление разнотипных элементов в контейнер")
    void testAddingVariousTypeElements() {
        container.add("Строковый элемент");
        container.add(255);
        container.add(3.14159);
        container.add(true);
        
        assertEquals(4, container.size(), "Контейнер должен содержать 4 элемента");
        assertFalse(container.isEmpty(), "Контейнер не должен быть пустым после добавления элементов");
    }
    
    /**
     * Тестирование добавления null-значений в контейнер.
     * Проверяет корректную обработку null-элементов.
     */
    @Test
    @DisplayName("Добавление null-элементов в контейнер")
    void testAddingNullElements() {
        container.add(null);
        container.add("Ненулевой элемент");
        container.add(null);
        
        assertEquals(3, container.size(), "Контейнер должен содержать 3 элемента включая null");
        assertTrue(container.contains(null), "Контейнер должен содержать null-элементы");
    }
    
    /**
     * Тестирование вставки элементов по конкретному индексу.
     * Проверяет корректность сдвига элементов и сохранения порядка.
     */
    @Test
    @DisplayName("Вставка элемента по заданному индексу")
    void testInsertElementAtSpecificIndex() {
        container.add("Первый");
        container.add("Третий");
        
        container.add(1, "Второй");
        
        assertEquals(3, container.size(), "После вставки должен быть 3 элемента");
        assertEquals("Первый", container.get(0), "Первый элемент должен остаться неизменным");
        assertEquals("Второй", container.get(1), "Второй элемент должен быть вставленным");
        assertEquals("Третий", container.get(2), "Третий элемент должен быть сдвинут");
    }
    
    /**
     * Тестирование вставки по некорректным индексам.
     * Проверяет обработку граничных случаев и генерацию исключений.
     */
    @Test
    @DisplayName("Вставка по недопустимым индексам")
    void testInsertAtInvalidIndicesThrowsException() {
        assertThrows(ContainerException.class, () -> container.add(-1, "Элемент"),
            "Должно быть выброшено исключение при отрицательном индексе");
        
        assertThrows(ContainerException.class, () -> container.add(1, "Элемент"),
            "Должно быть выброшено исключение при индексе превышающем размер");
    }
    
    /**
     * Тестирование извлечения элементов по валидным индексам.
     * Проверяет возврат корректных значений для различных типов данных.
     */
    @Test
    @DisplayName("Извлечение элементов по корректным индексам")
    void testRetrievingElementsByValidIndices() {
        container.add("Текстовая строка");
        container.add(1000);
        container.add(2.71828);
        
        assertEquals("Текстовая строка", container.get(0), 
            "Должен возвращаться корректный строковый элемент");
        assertEquals(1000, container.get(1), 
            "Должен возвращаться корректный целочисленный элемент");
        assertEquals(2.71828, container.get(2), 
            "Должен возвращаться корректный элемент с плавающей точкой");
    }
    
    /**
     * Тестирование извлечения по некорректным индексам.
     * Проверяет генерацию исключений для различных невалидных сценариев.
     */
    @Test
    @DisplayName("Извлечение по недопустимым индексам")
    void testRetrievingByInvalidIndicesThrowsException() {
        assertThrows(ContainerException.class, () -> container.get(0),
            "Должно быть выброшено исключение при обращении к пустому контейнеру");
        
        container.add("Единственный элемент");
        
        assertThrows(ContainerException.class, () -> container.get(1),
            "Должно быть выброшено исключение при индексе равном размеру");
        assertThrows(ContainerException.class, () -> container.get(-1),
            "Должно быть выброшено исключение при отрицательном индексе");
    }
    
    /**
     * Тестирование удаления элементов по индексу.
     * Проверяет возврат корректного значения и обновление структуры контейнера.
     */
    @Test
    @DisplayName("Удаление элемента по индексу")
    void testRemovalByIndex() {
        container.add("Alpha");
        container.add("Beta");
        container.add("Gamma");
        
        Object removedElement = container.remove(1);
        
        assertEquals("Beta", removedElement, "Должен возвращаться корректный удаленный элемент");
        assertEquals(2, container.size(), "Размер должен уменьшиться на 1 после удаления");
        assertEquals("Alpha", container.get(0), "Первый элемент должен остаться неизменным");
        assertEquals("Gamma", container.get(1), "Третий элемент должен сместиться на позицию второго");
    }
    
    /**
     * Тестирование удаления элементов по значению.
     * Проверяет успешное удаление существующих элементов.
     */
    @Test
    @DisplayName("Удаление элемента по значению")
    void testRemovalByValue() {
        container.add("Москва");
        container.add("Санкт-Петербург");
        container.add("Новосибирск");
        
        boolean removalResult = container.remove("Санкт-Петербург");
        
        assertTrue(removalResult, "Должен возвращаться true при успешном удалении");
        assertEquals(2, container.size(), "Размер должен уменьшиться после удаления");
        assertFalse(container.contains("Санкт-Петербург"), 
            "Контейнер не должен содержать удаленный элемент");
    }
    
    /**
     * Тестирование попытки удаления несуществующего элемента.
     * Проверяет возврат false и сохранение состояния контейнера.
     */
    @Test
    @DisplayName("Попытка удаления отсутствующего элемента")
    void testRemovalOfNonExistentElement() {
        container.add("Существующий элемент 1");
        container.add("Существующий элемент 2");
        
        boolean removalResult = container.remove("Несуществующий элемент");
        
        assertFalse(removalResult, "Должен возвращаться false при попытке удаления отсутствующего элемента");
        assertEquals(2, container.size(), "Размер контейнера не должен измениться");
    }
    
    /**
     * Тестирование проверки наличия элементов в контейнере.
     * Проверяет корректность работы с различными типами элементов включая null.
     */
    @Test
    @DisplayName("Проверка наличия элементов в контейнере")
    void testElementExistenceChecking() {
        container.add("Присутствующий элемент");
        container.add(null);
        container.add(42);
        
        assertTrue(container.contains("Присутствующий элемент"), 
            "Должен находиться существующий строковый элемент");
        assertTrue(container.contains(null), 
            "Должен находиться null-элемент");
        assertTrue(container.contains(42), 
            "Должен находиться существующий числовой элемент");
        assertFalse(container.contains("Отсутствующий элемент"), 
            "Не должен находиться отсутствующий элемент");
    }
    
    /**
     * Тестирование поиска индексов элементов.
     * Проверяет корректность определения позиций элементов включая дубликаты и null.
     */
    @Test
    @DisplayName("Поиск индексов элементов")
    void testElementIndexFinding() {
        container.add("Дубликат");
        container.add("Уникальный");
        container.add("Дубликат");
        container.add(null);
        
        assertEquals(0, container.findIndex("Дубликат"), 
            "Должен возвращаться индекс первого вхождения дубликата");
        assertEquals(1, container.findIndex("Уникальный"), 
            "Должен возвращаться индекс уникального элемента");
        assertEquals(3, container.findIndex(null), 
            "Должен возвращаться индекс null-элемента");
        assertEquals(-1, container.findIndex("Отсутствующий"), 
            "Должен возвращаться -1 для отсутствующего элемента");
    }
    
    /**
     * Тестирование полной очистки контейнера.
     * Проверяет сброс размера и состояния контейнера.
     */
    @Test
    @DisplayName("Полная очистка контейнера")
    void testContainerClearing() {
        container.add("Элемент 1");
        container.add("Элемент 2");
        container.add("Элемент 3");
        
        container.clear();
        
        assertEquals(0, container.size(), "Размер должен быть сброшен в 0");
        assertTrue(container.isEmpty(), "Контейнер должен быть пустым после очистки");
    }
    
    /**
     * Тестирование преобразования контейнера в массив.
     * Проверяет создание корректного массива с сохранением порядка элементов.
     */
    @Test
    @DisplayName("Преобразование контейнера в массив")
    void testConversionToArray() {
        container.add("Первый");
        container.add(200);
        container.add(null);
        container.add(3.14);
        
        Object[] resultArray = container.toArray();
        
        assertNotNull(resultArray, "Результирующий массив не должен быть null");
        assertEquals(4, resultArray.length, "Длина массива должна соответствовать размеру контейнера");
        assertEquals("Первый", resultArray[0], "Первый элемент массива должен соответствовать контейнеру");
        assertEquals(200, resultArray[1], "Второй элемент массива должен соответствовать контейнеру");
        assertNull(resultArray[2], "Третий элемент массива должен быть null");
        assertEquals(3.14, resultArray[3], "Четвертый элемент массива должен соответствовать контейнеру");
    }
    
    /**
     * Тестирование автоматического расширения внутреннего массива.
     * Проверяет корректную работу при превышении начальной емкости.
     */
    @Test
    @DisplayName("Автоматическое расширение при заполнении")
    void testAutomaticCapacityExpansion() {
        final int initialCapacity = 5;
        final int elementsToAdd = 15;
        
        ObjectContainer smallContainer = new ObjectContainer(initialCapacity);
        
        for (int i = 0; i < elementsToAdd; i++) {
            smallContainer.add("Элемент " + i);
        }
        
        assertEquals(elementsToAdd, smallContainer.size(), 
            "Контейнер должен содержать все добавленные элементы после расширения");
    }
    
    /**
     * Тестирование строкового представления контейнера.
     * Проверяет корректность формата для различных состояний контейнера.
     */
    @Test
    @DisplayName("Строковое представление контейнера")
    void testStringRepresentation() {
        assertEquals("[]", container.toString(), 
            "Строковое представление пустого контейнера должно быть '[]'");
        
        container.add("Строка");
        container.add(100);
        
        String stringRepresentation = container.toString();
        assertTrue(stringRepresentation.startsWith("["), 
            "Строковое представление должно начинаться с '['");
        assertTrue(stringRepresentation.endsWith("]"), 
            "Строковое представление должно заканчиваться ']'");
        assertTrue(stringRepresentation.contains("Строка"), 
            "Строковое представление должно содержать строковые элементы");
        assertTrue(stringRepresentation.contains("100"), 
            "Строковое представление должно содержать числовые элементы");
    }
    
    /**
     * Комплексный тест, имитирующий реальное использование контейнера.
     * Проверяет взаимодействие различных операций в последовательном сценарии.
     */
    @Test
    @DisplayName("Комплексный сценарий использования контейнера")
    void testComplexUsageScenario() {
        assertTrue(container.isEmpty(), "Контейнер должен быть пустым initially");
        
        container.add("Начальный элемент");
        container.add(1, "Вставленный элемент");
        container.add("Конечный элемент");
        
        assertEquals(3, container.size(), "Должно быть 3 элемента после операций добавления");
        
        container.remove(1);
        assertEquals(2, container.size(), "Должно быть 2 элемента после удаления");
        
        container.clear();
        assertTrue(container.isEmpty(), "Контейнер должен быть пустым после очистки");
        assertEquals(0, container.size(), "Размер должен быть 0 после очистки");
    }
}