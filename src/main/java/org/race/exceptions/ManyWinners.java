package org.race.exceptions;

public class ManyWinners extends Exception {
    public ManyWinners() {
        super("Введено слишком много призеров (более 3х)");
    }
}

