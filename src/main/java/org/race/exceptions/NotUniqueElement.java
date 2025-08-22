package org.race.exceptions;

public class NotUniqueElement extends Exception {
    public NotUniqueElement() {
        super("Некорректный ввод данных.");
    }

    public NotUniqueElement(String message) {
        super(message);
    }
}

