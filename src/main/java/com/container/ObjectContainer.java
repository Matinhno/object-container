package com.container;

import com.container.exceptions.ContainerException;
import java.util.Objects;

/**
 * Универсальный контейнер для хранения объектов различных типов.
 * Реализует механизм динамического массива с автоматическим расширением при необходимости.
 * Поддерживает базовые операции управления элементами: добавление, удаление, поиск, доступ по индексу.
 * 
 * @author Матвеев Антон
 * @version 1.0
 */
public class ObjectContainer {
    
    /**
     * Внутренний массив, используемый для хранения элементов контейнера
     */
    private Object[] elements;
    
    /**
     * Текущее количество элементов, содержащихся в контейнере
     */
    private int size;
    
    /**
     * Стандартная начальная емкость контейнера при создании без параметров
     */
    private static final int DEFAULT_CAPACITY = 10;
    
    /**
     * Множитель для увеличения размера внутреннего массива при его расширении
     */
    private static final double GROWTH_FACTOR = 1.5;
    
    /**
     * Конструктор по умолчанию. Создает контейнер со стандартной емкостью.
     */
    public ObjectContainer() {
        this(DEFAULT_CAPACITY);
    }
    
    /**
     * Конструктор с параметром начальной емкости.
     *
     * @param initialCapacity начальная емкость создаваемого контейнера
     * @throws ContainerException если указанная емкость меньше или равна нулю
     */
    public ObjectContainer(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new ContainerException(
                "Начальная емкость должна быть положительным числом. Получено: " + initialCapacity
            );
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }
    
    /**
     * Добавляет указанный элемент в конец контейнера.
     *
     * @param element добавляемый элемент (допускается значение null)
     * @return true в соответствии с контрактом методов добавления в Java коллекциях
     */
    public boolean add(Object element) {
        ensureCapacity(size + 1);
        elements[size] = element;
        size++;
        return true;
    }
    
    /**
     * Вставляет элемент в заданную позицию контейнера.
     * Существующие элементы, начиная с указанной позиции, сдвигаются вправо.
     *
     * @param index позиция для вставки элемента (от 0 до size включительно)
     * @param element вставляемый элемент
     * @throws ContainerException если индекс находится вне допустимого диапазона
     */
    public void add(int index, Object element) {
        validateIndexForInsertion(index);
        ensureCapacity(size + 1);
        
        // Сдвиг элементов для освобождения места
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = element;
        size++;
    }
    
    /**
     * Извлекает элемент по указанному индексу.
     *
     * @param index индекс извлекаемого элемента
     * @return элемент, расположенный по указанному индексу
     * @throws ContainerException если индекс находится вне допустимого диапазона
     */
    public Object get(int index) {
        validateIndex(index);
        return elements[index];
    }
    
    /**
     * Удаляет элемент по указанному индексу.
     * Все последующие элементы сдвигаются влево для заполнения образовавшейся пустоты.
     *
     * @param index индекс удаляемого элемента
     * @return удаленный элемент
     * @throws ContainerException если индекс находится вне допустимого диапазона
     */
    public Object remove(int index) {
        validateIndex(index);
        
        Object removedElement = elements[index];
        int numShifted = size - index - 1;
        
        if (numShifted > 0) {
            System.arraycopy(elements, index + 1, elements, index, numShifted);
        }
        
        elements[--size] = null; // Помощь сборщику мусора
        return removedElement;
    }
    
    /**
     * Удаляет первое вхождение указанного элемента из контейнера.
     *
     * @param element элемент, который необходимо удалить
     * @return true если элемент был найден и удален, false если элемент не найден
     */
    public boolean remove(Object element) {
        int elementIndex = findIndex(element);
        if (elementIndex != -1) {
            remove(elementIndex);
            return true;
        }
        return false;
    }
    
    /**
     * Проверяет наличие указанного элемента в контейнере.
     *
     * @param element искомый элемент
     * @return true если элемент присутствует в контейнере, false в противном случае
     */
    public boolean contains(Object element) {
        return findIndex(element) != -1;
    }
    
    /**
     * Осуществляет поиск индекса первого вхождения указанного элемента.
     *
     * @param element элемент, индекс которого требуется найти
     * @return индекс первого вхождения элемента или -1 если элемент не найден
     */
    public int findIndex(Object element) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(element, elements[i])) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Возвращает текущее количество элементов в контейнере.
     *
     * @return количество элементов в контейнере
     */
    public int size() {
        return size;
    }
    
    /**
     * Определяет, пуст ли контейнер.
     *
     * @return true если контейнер не содержит элементов, false в противном случае
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Очищает контейнер, удаляя все содержащиеся в нем элементы.
     */
    public void clear() {
        // Обнуление ссылок для помощи сборщику мусора
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }
    
    /**
     * Создает и возвращает массив, содержащий все элементы контейнера.
     *
     * @return массив, содержащий все элементы контейнера в правильном порядке
     */
    public Object[] toArray() {
        Object[] resultArray = new Object[size];
        System.arraycopy(elements, 0, resultArray, 0, size);
        return resultArray;
    }
    
    /**
     * Гарантирует, что емкость контейнера достаточна для размещения минимального количества элементов.
     * При необходимости увеличивает размер внутреннего массива.
     *
     * @param minCapacity минимальная требуемая емкость
     */
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            int newCapacity = Math.max((int)(elements.length * GROWTH_FACTOR), minCapacity);
            Object[] expandedArray = new Object[newCapacity];
            System.arraycopy(elements, 0, expandedArray, 0, size);
            elements = expandedArray;
        }
    }
    
    /**
     * Проверяет валидность индекса для операций получения и удаления.
     *
     * @param index проверяемый индекс
     * @throws ContainerException если индекс выходит за границы [0, size-1]
     */
    private void validateIndex(int index) {
        if (index < 0 || index >= size) {
            throw new ContainerException(
                "Индекс выходит за границы контейнера. Допустимый диапазон: [0, " + (size - 1) + 
                "]. Получено: " + index
            );
        }
    }
    
    /**
     * Проверяет валидность индекса для операций вставки.
     *
     * @param index проверяемый индекс
     * @throws ContainerException если индекс выходит за границы [0, size]
     */
    private void validateIndexForInsertion(int index) {
        if (index < 0 || index > size) {
            throw new ContainerException(
                "Недопустимый индекс для вставки. Допустимый диапазон: [0, " + size + 
                "]. Получено: " + index
            );
        }
    }
    
    /**
     * Формирует строковое представление содержимого контейнера.
     * Элементы выводятся в формате: [элемент1, элемент2, ..., элементN]
     *
     * @return строковое представление контейнера
     */
    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        
        StringBuilder representation = new StringBuilder();
        representation.append("[");
        for (int i = 0; i < size; i++) {
            representation.append(elements[i]);
            if (i < size - 1) {
                representation.append(", ");
            }
        }
        representation.append("]");
        return representation.toString();
    }
}