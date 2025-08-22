package org.race.validators;

import org.race.exceptions.*;
import org.race.exceptions.EmptyString;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashSet;

public class DataValidator {
    private static final Logger logger = LogManager.getLogger(DataValidator.class);

    public static void validator_add_data_empty(Object[] data) throws EmptyString {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == null || data[i].toString().trim().isEmpty()) {
                logger.error("Validation failed: Element at index " + i + " is empty or null.");
                throw new EmptyString();
            }
        }
    }

    public static void validator_add_one_data_incorrect(String data, int i, int maxlen, String[] names) throws IncorrectInput {

        if (!data.matches("[a-zA-Z\\s]+")) { // Допускаем буквы, цифры и пробелы
            logger.error("Validation failed: Element at index " + names[i] + " contains invalid characters.");
            throw new IncorrectInput("Поле " + names[i+1] + " некорректно введено");
        }

        if (data.length() > maxlen) {
            logger.error("Validation failed: Element at index " + names[i] + " exceeds 15 characters.");
            throw new IncorrectInput("Поле " + names[i+1] + " превышает введённое количество символов");
        }
    }

    public static void validator_add_data_incorrect(Object[] data, String condition, int maxlen, String[] names) throws IncorrectInput {

        for (int i=0; i<data.length; i++){
            if (condition.equals("tracks") && (i==1)) continue;
            if (condition.equals("schedules") && ((i==1)||(i==3))) continue;
            if (condition.equals("racers") && ((i==2) || (i==3))) continue;
            //if (condition.equals("teams") && (i==1)) continue;
            DataValidator.validator_add_one_data_incorrect(data[i].toString(), i, maxlen, names);
        }
    }

    public static void validator_add_data_int(Object[] data, int num_of_int, int maxlen) throws IncorrectInput, NotIntInput {
        String value = data[num_of_int].toString().trim();
        if ((!value.matches("\\d+")) || (Integer.parseInt(value)<0)) {
            logger.error("Validation failed: Element at index " + num_of_int + " contains invalid characters.");
            throw new NotIntInput();
        }
        if (value.length() > maxlen) {
            logger.error("Validation failed: Element at index " + num_of_int + " exceeds" + maxlen + "characters.");
            throw new IncorrectInput();
        }
    }

    public static void validator_add_data_date(Object[] data, int num_of_date) throws NotDateInput {
        String value = data[num_of_date].toString().trim();

        // Проверка на соответствие формату YYYY-MM-DD
        if (!value.matches("\\d{4}-\\d{2}-\\d{2}")) {
            logger.error("Validation failed: Element at index " + num_of_date + " is not in the format YYYY-MM-DD.");
            throw new NotDateInput();
        }
        try {
            LocalDate date = LocalDate.parse(value);

            // Проверка на корректность месяца и дня
            int month = date.getMonthValue();
            int day = date.getDayOfMonth();

        } catch (DateTimeParseException e) {
            logger.error("Validation failed: Element at index " + num_of_date + " is not a valid date.");
            throw new NotDateInput();
        }

    }

    public static void validator_add_data_unique(Object[] addData, String condition, EntityManagerFactory emf) throws NotUniqueElement {
        EntityManager em = emf.createEntityManager();

        try {
            if (condition.equals("racers")) {
                // Получаем имя и фамилию из массива addData
                String firstName = (String) addData[0];
                String lastName = (String) addData[1];

                // Выполняем запрос, чтобы найти существующего гонщика с таким именем и фамилией
                Long count = em.createQuery(
                                "SELECT COUNT(r) FROM Racer r WHERE r.racer_name = :firstName AND r.racer_last_name = :lastName",
                                Long.class)
                        .setParameter("firstName", firstName)
                        .setParameter("lastName", lastName)
                        .getSingleResult();

                // Если count > 0, значит такой гонщик уже существует
                logger.info("Count:"+ count);
                if (count > 0) {
                    throw new NotUniqueElement("Гонщик " + firstName + " " + lastName + " уже существует");
                }
            } else if (condition.equals("teams")) {
                // Получаем имя и фамилию из массива addData
                String teamName = (String) addData[0];

                // Выполняем запрос, чтобы найти существующего гонщика с таким именем и фамилией
                Long count = em.createQuery(
                                "SELECT COUNT(r) FROM Team r WHERE r.team_name = :teamName",
                                Long.class)
                        .setParameter("teamName", teamName)
                        .getSingleResult();

                // Если count > 0, значит такой гонщик уже существует
                if (count > 0) {
                    throw new NotUniqueElement("Команда " + teamName + " уже существует");
                }
            } else if (condition.equals("tracks")) {
                // Получаем имя и фамилию из массива addData
                String trackPlace = (String) addData[0];

                // Выполняем запрос, чтобы найти существующего гонщика с таким именем и фамилией
                Long count = em.createQuery(
                                "SELECT COUNT(r) FROM Track r WHERE r.track_place = :trackPlace",
                                Long.class)
                        .setParameter("trackPlace", trackPlace)
                        .getSingleResult();

                // Если count > 0, значит такой гонщик уже существует
                if (count > 0) {
                    throw new NotUniqueElement("Трек " + trackPlace + " уже существует");
                }
            } else if (condition.equals("competitions")) {
                // Получаем имя и фамилию из массива addData
                String competitionName = (String) addData[0];

                // Выполняем запрос, чтобы найти существующего гонщика с таким именем и фамилией
                Long count = em.createQuery(
                                "SELECT COUNT(r) FROM Competition r WHERE r.competition_name = :competitionName",
                                Long.class)
                        .setParameter("competitionName", competitionName)
                        .getSingleResult();

                // Если count > 0, значит такой гонщик уже существует
                if (count > 0) {
                    throw new NotUniqueElement("Соревнование " + competitionName + " уже существует");
                }
            } else if (condition.equals("schedules")) {
                // Получаем данные из массива addData
                String competitionName = (String) addData[0];
                String date = (String) addData[1];
                String track = (String) addData[2];

                // Преобразуем дату из String в LocalDate
                LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                // Выполняем запрос, чтобы найти существующее событие
                Long count = em.createQuery(
                                "SELECT COUNT(s) FROM Schedule s " +
                                        "WHERE s.competition.competition_name = :competitionName " +
                                        "AND s.date = :localDate " +
                                        "AND s.track_of_schedule.track_place = :trackName", Long.class)
                        .setParameter("competitionName", competitionName)
                        .setParameter("localDate", localDate)
                        .setParameter("trackName", track)
                        .getSingleResult();

                // Если count > 0, значит такое событие уже существует
                if (count > 0) {
                    throw new NotUniqueElement("Событие с названием '" + competitionName +
                            "', датой '" + date +
                            "' и треком '" + track + "' уже существует.");
                }
            }
        } finally {
            em.close();
        }
    }


    public static void validator_add_data_unique_list(Object[] data, int num_of_el, String condition) throws NotUniqueElement {
        try {
            // Извлечение данных по указанному индексу
            String value = data[num_of_el].toString();

            // Разбиваем строку с командами на отдельные элементы
            String[] teams = value.split(","); // Команды разделены запятыми, измените разделитель при необходимости

            // Проверяем на уникальность с использованием HashSet
            HashSet<String> uniqueTeams = new HashSet<>();
            for (String team : teams) {
                team = team.trim(); // Убираем лишние пробелы
                if (!uniqueTeams.add(team)) {
                    if (condition.equals("schedules")){
                        // Если команда уже существует в HashSet, то она дублируется
                        throw new NotUniqueElement("Команда \"" + team + "\" повторяется.");
                    } else if (condition.equals("tracks")) {
                        throw new NotUniqueElement("Трасса \"" + team + "\" повторяется.");
                    }
                }
            }
        } catch (IndexOutOfBoundsException e) {
            throw new NotUniqueElement("Указанный индекс выходит за пределы массива.");
        } catch (NullPointerException e) {
            throw new NotUniqueElement("Передан пустой массив или значение по индексу отсутствует.");
        }
    }

    public static void validator_add_data_amount(Object[] data, int num_of_el) throws ManyWinners {
        String value = data[num_of_el].toString();
        String[] teams = value.split(","); // Команды разделены запятыми, измените разделитель при необходимости
        if (teams.length > 3){
            throw new ManyWinners();
        }
    }
}
