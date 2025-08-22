package org.race.exceptions;

public class DontExistData extends Exception{
    public DontExistData() {
        super ("Несоответствие с базой данных");
    }
    public DontExistData(String message) {
        super(message);
    }
}
