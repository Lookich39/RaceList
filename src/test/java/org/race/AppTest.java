package org.race; // Отдельный пакет для тестов
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class AppTest {

    @Test
    void testRacerIdGetterAndSetter() {
        Racer racer = new Racer();
        int expectedId = 1;

        racer.setRacer_id(expectedId);
        int actualId = racer.getRacer_id();

        assertEquals(expectedId, actualId, "Геттер и сеттер racer_id работают некорректно");
    }

    @Test
    void testRacerNameGetterAndSetter() {
        Racer racer = new Racer();
        String expectedName = "John";

        racer.setRacer_name(expectedName);
        String actualName = racer.getRacer_name();

        assertEquals(expectedName, actualName, "Геттер и сеттер racer_name работают некорректно");
    }

    @Test
    void testRacerLastNameGetterAndSetter() {
        Racer racer = new Racer();
        String expectedLastName = "Doe";

        racer.setRacer_last_name(expectedLastName);
        String actualLastName = racer.getRacer_last_name();

        assertEquals(expectedLastName, actualLastName, "Геттер и сеттер racer_last_name работают некорректно");
    }

    @Test
    void testRacerPointGetterAndSetter() {
        Racer racer = new Racer();
        int expectedPoints = 100;

        racer.setRacer_point(expectedPoints);
        int actualPoints = racer.getRacer_point();

        assertEquals(expectedPoints, actualPoints, "Геттер и сеттер racer_point работают некорректно");
    }

    @Test
    void testRacerTeamGetterAndSetter() {
        Racer racer = new Racer();
        Team expectedTeam = new Team(); // Создайте объект команды для теста

        racer.setRacer_team(expectedTeam);
        Team actualTeam = racer.getRacer_team();

        assertEquals(expectedTeam, actualTeam, "Геттер и сеттер racer_team работают некорректно");
    }
}
