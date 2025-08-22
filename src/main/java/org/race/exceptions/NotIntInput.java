package org.race.exceptions;

public class NotIntInput extends Exception {
    public NotIntInput() {
        super ("Введите корректное число!");
    }
    public NotIntInput(String message) {
        super(message);
    }
}
