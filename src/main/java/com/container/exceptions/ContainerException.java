package com.container.exceptions;

/**
 * Неконтролируемое исключение, возникающее при операциях с контейнером.
 * Наследуется от {@code RuntimeException}, что избавляет от необходимости
 * объявлять его в сигнатурах методов.
 * 
 * @author Матвеев Антон
 * @version 1.0
 */
public class ContainerException extends RuntimeException {

    /**
     * Конструирует исключение с заданным описанием ошибки.
     *
     * @param message детализированно   е описание возникшей проблемы
     */
    public ContainerException(String message) {
        super(message);
    }

    /**
     * Конструирует исключение с заданным описанием и исходной причиной.
     *
     * @param message детализированное описание возникшей проблемы
     * @param cause первоначальное исключение, послужившее причиной данной ошибки
     */
    public ContainerException(String message, Throwable cause) {
        super(message, cause);
    }
}