package org.race.exceptions;

public class IncorrectInput extends Exception {
    public IncorrectInput() {
        super ("Введите корректные данные!");
    }
    public IncorrectInput(String message) {
        super(message);
    }
}
