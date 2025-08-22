package org.race;

import org.apache.logging.log4j.core.util.datetime.DateParser;
import org.race.exceptions.*;
import org.race.validators.*;

import net.sf.jasperreports.engine.data.JRXmlDataSource;
import org.w3c.dom.*;

import java.awt.BorderLayout;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.xml.crypto.Data;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AppNew {
    // Объявления графических компонентов
    private JFrame raceList;
    private JButton saveData;
    private JButton loadDataFromXmlBtn;
    private JToolBar toolBar;
    private String condition="racers";
    private boolean xml=false;
    private JPanel MainPanel;
    private JTable table;
    private int intId;
    private EntityManager em;
    private JTextField name_field;
    private JTextField last_name_field;
    private JTextField points_field;
    private JComboBox team_field;
    private JTextField team_name_field;
    private JComboBox team_find_name_field;
    private JTextField track_place_field;
    private JTextField track_winners_field;
    private JTextField competition_name_field;
    private JComboBox competition_field;
    private JTextField date_field;
    private JComboBox track_of_schedule_field;
    private JTextField teams_of_schedule_field;
    private JPanel buttonsPane;
    private JPanel saveButtonPanel;
    private ImageIcon originalSaveIcon;
    private ImageIcon originalXmlIcon;
    private Image scaledSaveImage;
    private Image scaledXmlImage;
    private ImageIcon scaledSaveIcon;
    private ImageIcon scaledXmlIcon;
    private JButton racers;
    private JButton teams;
    private JButton tracks;
    private JButton schedules;
    private JButton competitions;
    private JScrollPane TableScrollPane;
    private JPanel buttonDownPanel;
    private JButton addNewBtn;
    private JButton editBtn;
    private JButton deleteBtn;
    private JButton saveTeamBtn;
    private JButton findTeamBtn;
    private JFrame frameAdd;
    private JFrame frameEdit;
    private Object[] addData;
    private JButton saveAddBtn;
    private JButton saveEditBtn;
    private String[] columnnNamesRacers;
    private String[] columnnNamesTeams;
    private String[] columnnNamesCompetitions;
    private String[] columnnNamesSchedules;
    private String[] columnnNamesTracks;

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("race_persistence");
    private static final Logger logger = LogManager.getLogger(AppNew.class);

    public void initListener(){
        racers.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                condition = "racers";
                logger.info("Condition set to 'racers'.");
                updateTable(condition, TableScrollPane);
                updateBtnDownPanel(condition);
                intId=0;
                logger.debug("Table updated for 'racers'.");
            }
        });

        teams.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                condition = "teams";
                logger.info("Condition set to 'teams'.");
                updateTable(condition, TableScrollPane);
                updateBtnDownPanel(condition);
                intId=0;
                logger.debug("Table updated for 'teams'.");
            }
        });

        tracks.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                condition = "tracks";
                logger.info("Condition set to 'tracks'.");
                updateTable(condition, TableScrollPane);
                updateBtnDownPanel(condition);
                intId=0;
                logger.debug("Table updated for 'tracks'.");

            }
        });

        schedules.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                condition = "schedules";
                logger.info("Condition set to 'schedules'.");
                updateTable(condition, TableScrollPane);
                updateBtnDownPanel(condition);
                intId=0;
                logger.debug("Table updated for 'schedules'.");

            }
        });

        competitions.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                condition = "competitions";
                logger.info("Condition set to 'competitions'.");
                updateTable(condition, TableScrollPane);
                updateBtnDownPanel(condition);
                intId=0;
                logger.debug("Table updated for 'competitions'.");
                //saveXml(condition);

            }
        });

        saveData.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAllDataToXml();
                logger.info("Data saved to xml and pdf");
            }
        });

        loadDataFromXmlBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xml = !xml;
                checkCondition(condition);
                logger.info("Data loaded from xml");
            }
        });

        addNewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logger.info("New data addition initiated for condition: " + condition);
                frameAdd = new JFrame("Добавление");

                if (condition.equals("racers")){
                    initAddNewRacerFrame(frameAdd);

                } else if (condition.equals("teams")) {
                    initAddNewTeamFrame(frameAdd);

                } else if (condition.equals("tracks")) {
                    initAddNewTrackFrame(frameAdd);

                } else if (condition.equals("competitions")) {
                    initAddNewCompetitionFrame(frameAdd);

                } else if (condition.equals("schedules")) {
                    initAddNewScheduleFrame(frameAdd);
                }

                initAddSaveAddBtnForAddFrame(frameAdd);

                frameAdd.setLocationRelativeTo(null);
                frameAdd.setVisible(true);
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int dialogResult = JOptionPane.showConfirmDialog(null, "Вы уверены, что хотите удалить данные?", "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    logger.warn("Attempting to delete data for condition: " + condition);
                    try {
                        deleteData(condition, intId);
                        logger.info("Data deleted for condition: " + condition);
                    } catch (NullDeleteString ex) {
                        logger.error("Failed to delete data: " + ex.getMessage());
                        JOptionPane.showMessageDialog(raceList, ex.toString());
                    }
                    updateTable(condition, TableScrollPane);
                    logger.debug("Table updated after deletion for condition: " + condition);
                }
            }
        });

        editBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logger.warn("Attempting to edit data for condition: " + condition);
                try {
                    if (intId==0){
                        throw new NullDeleteString();
                    }
                    logger.info("New data edition initiated for condition: " + condition);
                    frameEdit = new JFrame("Редактирование");

                    if (condition.equals("racers")){
                        initAddNewRacerFrame(frameEdit);
                        Racer rc = getRacerById(intId);
                        name_field.setText(rc.getRacer_name());
                        last_name_field.setText(rc.getRacer_last_name());
                        points_field.setText(String.valueOf(rc.getRacer_point()));
                        Team tm = rc.getRacer_team();
                        team_field.setSelectedItem(tm.getTeam_name());

                    } else if (condition.equals("teams")) {
                        initAddNewTeamFrame(frameEdit);
                        Team tm = getTeamById(intId);
                        team_name_field.setText(tm.getTeam_name());


                    } else if (condition.equals("tracks")) {
                        initAddNewTrackFrame(frameEdit);
                        Track tk = getTrackById(intId);
                        track_place_field.setText(tk.getTrack_place());
                        List<Racer> racers = tk.getTrack_winners();
                        logger.info("Гонщики получены");
                        // Создаем строку с именами команд, разделенных запятой
                        StringBuilder racersStr = new StringBuilder();
                        for (int i = 0; i < racers.size(); i++) {
                            racersStr.append(racers.get(i).getRacer_last_name()); // Предполагаем, что у класса Team есть метод getTeam_name
                            if (i < racers.size() - 1) {
                                racersStr.append(", "); // Добавляем запятую между командами
                            }
                        }

                        // Устанавливаем текст в поле
                        track_winners_field.setText(racersStr.toString());

                    } else if (condition.equals("competitions")) {
                        initAddNewCompetitionFrame(frameEdit);
                        Competition cn = getCompetitionById(intId);
                        competition_name_field.setText(cn.getCompetition_name());

                    } else if (condition.equals("schedules")) {
                        initAddNewScheduleFrame(frameEdit);
                        Schedule sl = getScheduleById(intId);
                        Competition cmp = sl.getCompetition();
                        Track trk = sl.getTrack_of_schedule();
                        competition_field.setSelectedItem(cmp.getCompetition_name());
                        date_field.setText(String.valueOf(sl.getDate()));
                        track_of_schedule_field.setSelectedItem(trk.getTrack_place());

                        List<Team> teams = sl.getTeams_of_schedule();
                        logger.info("Команды получены");
                        // Создаем строку с именами команд, разделенных запятой
                        StringBuilder teamsStr = new StringBuilder();
                        for (int i = 0; i < teams.size(); i++) {
                            teamsStr.append(teams.get(i).getTeam_name()); // Предполагаем, что у класса Team есть метод getTeam_name
                            if (i < teams.size() - 1) {
                                teamsStr.append(", "); // Добавляем запятую между командами
                            }
                        }

                        // Устанавливаем текст в поле
                        teams_of_schedule_field.setText(teamsStr.toString());
                    }
                    initAddSaveAddBtnForEditFrame(frameEdit);
                    frameEdit.setLocationRelativeTo(null);
                    frameEdit.setVisible(true);
                    logger.info("Data edited for condition: " + condition);
                } catch (NullDeleteString | DontExistData ex) {
                    logger.error("Failed to edit data: " + ex.getMessage());
                    JOptionPane.showMessageDialog(raceList, ex.toString());
                }
                updateTable(condition, TableScrollPane);
                logger.debug("Table updated after edition for condition: " + condition);
            }
        });
    }

    public void initAddSaveAddBtnForAddFrame(JFrame frame){
        saveAddBtn = new JButton("Сохранить");
        saveAddBtn.setPreferredSize(new Dimension(10,30));
        frame.add(saveAddBtn, BorderLayout.SOUTH);

        saveAddBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logger.warn("Attempting to add data");

                try {
                    if (condition.equals("racers")) {
                        addData = new Object[]{
                                name_field.getText(),
                                last_name_field.getText(),
                                points_field.getText(),
                                team_field.getEditor().getItem().toString()
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition, 20, columnnNamesRacers);
                        DataValidator.validator_add_data_int(addData, 2, 7);
                        //DataValidator.validator_add_data_unique(addData, condition, emf);

                        addRacer(name_field.getText(), last_name_field.getText(), Integer.parseInt(points_field.getText()), team_field.getEditor().getItem().toString());
                        updateTable("racers", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    } else if (condition.equals("teams")) {
                        addData = new Object[]{
                                team_name_field.getText(),
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition,30, columnnNamesTeams);
                        DataValidator.validator_add_data_unique(addData, condition, emf);
                        addTeam(team_name_field.getText());
                        updateTable("teams", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    } else if (condition.equals("tracks")) {
                        addData = new Object[]{
                                track_place_field.getText(),
                                track_winners_field.getText()
                        };

                        List<String> racerNames = Arrays.stream(track_winners_field.getText().split(","))
                                .map(String::trim)
                                .collect(Collectors.toList());


                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition,30, columnnNamesTracks);

                        DataValidator.validator_add_data_unique_list(addData, 1, condition);
                        DataValidator.validator_add_data_unique(addData, condition, emf);
                        DataValidator.validator_add_data_amount(addData, 1);
                        addTrack(track_place_field.getText(), racerNames);
                        updateTable("tracks", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }  else if (condition.equals("competitions")) {
                        addData = new Object[]{
                                competition_name_field.getText(),
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition, 30, columnnNamesCompetitions);
                        DataValidator.validator_add_data_unique(addData, condition, emf);
                        addCompetition(competition_name_field.getText());
                        updateTable("competitions", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }  else if (condition.equals("schedules")) { // Новый блок для расписания
                        addData = new Object[]{
                                competition_field.getEditor().getItem().toString(),  // ID соревнования
                                date_field.getText(),         // Дата расписания
                                track_of_schedule_field.getEditor().getItem().toString(),        // ID трека
                                teams_of_schedule_field.getText()         // ID команд (через запятую)
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_date(addData, 1);
                        DataValidator.validator_add_data_incorrect(addData, condition,50, columnnNamesSchedules);
                        DataValidator.validator_add_data_unique_list(addData, 1, condition);
                        DataValidator.validator_add_data_unique(addData, condition, emf);

                        // Парсим данные
                        String competitionName = competition_field.getEditor().getItem().toString();
                        String date = date_field.getText();
                        String trackName = track_of_schedule_field.getEditor().getItem().toString();
                        List<String> teamNames = Arrays.stream(teams_of_schedule_field.getText().split(","))
                                .map(String::trim)
                                .collect(Collectors.toList());

                        // Добавляем расписание
                        addSchedule(competitionName, date, trackName, teamNames);
                        updateTable("schedules", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }
                    frame.dispose();
                    logger.info("Data added");
                } catch (EmptyString | IncorrectInput | DontExistData | NotIntInput | NotDateInput | NotUniqueElement |
                         ManyWinners ex) {
                    logger.error("Failed to add data: " + ex.getMessage());
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
                logger.info("Saved new element of " + condition);
                //intId = 0;
            }
        });
    }

    public void initAddSaveAddBtnForEditFrame(JFrame frame){
        saveEditBtn = new JButton("Сохранить");
        saveEditBtn.setPreferredSize(new Dimension(10,30));
        frame.add(saveEditBtn, BorderLayout.SOUTH);

        saveEditBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logger.warn("Attempting to edit data");

                try {
                    if (condition.equals("racers")) {
                        addData = new Object[]{
                                name_field.getText(),
                                last_name_field.getText(),
                                points_field.getText(),
                                team_field.getEditor().getItem().toString()
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition, 20, columnnNamesRacers);
                        DataValidator.validator_add_data_int(addData, 2, 7);
                        //logger.info("Id:"+intId);
                        //logger.info("name_field:"+name_field.getText());
                        editRacer(intId, name_field.getText(), last_name_field.getText(), Integer.parseInt(points_field.getText()), team_field.getEditor().getItem().toString());

                        updateTable("racers", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }
                    else if (condition.equals("teams")) {
                        addData = new Object[]{
                                team_name_field.getText(),
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition, 30, columnnNamesTeams);
                        editTeam(intId, team_name_field.getText());
                        updateTable("teams", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    } else if (condition.equals("tracks")) {
                        addData = new Object[]{
                                track_place_field.getText(),
                                track_winners_field.getText()
                        };

                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_unique_list(addData, 1, condition);
                        DataValidator.validator_add_data_amount(addData, 1);
                        DataValidator.validator_add_data_incorrect(addData, condition,30, columnnNamesTracks);

                        List<String> racerNames = Arrays.stream(track_winners_field.getText().split(","))
                                .map(String::trim)
                                .collect(Collectors.toList());
                        editTrack(intId, track_place_field.getText(), racerNames);
                        updateTable("tracks", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }  else if (condition.equals("competitions")) {
                        addData = new Object[]{
                                competition_name_field.getText(),
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_incorrect(addData, condition,30, columnnNamesCompetitions);
                        editCompetition(intId, competition_name_field.getText());
                        updateTable("competitions", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }  else if (condition.equals("schedules")) { // Новый блок для расписания
                        addData = new Object[]{
                                competition_field.getEditor().getItem().toString(),  // ID соревнования
                                date_field.getText(),         // Дата расписания
                                track_of_schedule_field.getEditor().getItem().toString(),        // ID трека
                                teams_of_schedule_field.getText()         // ID команд (через запятую)
                        };
                        DataValidator.validator_add_data_empty(addData);
                        DataValidator.validator_add_data_date(addData, 1);
                        DataValidator.validator_add_data_incorrect(addData, condition,50, columnnNamesSchedules);
                        DataValidator.validator_add_data_unique_list(addData, 3, condition);

                        // Парсим данные
                        String competitionName = competition_field.getEditor().getItem().toString();
                        String date = date_field.getText();
                        String trackName = track_of_schedule_field.getEditor().getItem().toString();
                        List<String> teamNames = Arrays.stream(teams_of_schedule_field.getText().split(","))
                                .map(String::trim)
                                .collect(Collectors.toList());

                        // Добавляем расписание
                        editSchedule(intId, competitionName, date, trackName, teamNames);
                        updateTable("schedules", TableScrollPane);
                        logger.debug("Table updated after addition for condition: " + condition);
                    }
                    frame.dispose();
                    logger.info("Data added");
                } catch (EmptyString | IncorrectInput | DontExistData | NotIntInput | NotDateInput | NotUniqueElement |
                         ManyWinners ex) {
                    logger.error("Failed to add data: " + ex.getMessage());
                    JOptionPane.showMessageDialog(frame, ex.toString());
                } finally {
                    logger.info("Saved new element of " + condition);
                }
                //intId=0;
            }
        });
    }


    public void initAddNewScheduleFrame(JFrame frame){
        logger.debug("Preparing UI for adding a new schedule.");
        frame.setSize(400,200);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10)); // Панель с GridLayout
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

        // Добавляем метки и текстовые поля
        JLabel competition = new JLabel("Competition:");
        competition_field = new JComboBox<>();
        competition_field.setEditable(true);
        loadCompetitionsIntoComboBox(competition_field);

        JLabel date = new JLabel("Date(YYYY-MM-DD):");
        date_field = new JTextField(15);

        JLabel track_of_schedule = new JLabel("Track of schedule:");
        track_of_schedule_field = new JComboBox<>();
        track_of_schedule_field.setEditable(true);
        loadTracksIntoComboBox(track_of_schedule_field);

        JLabel teams_of_schedule = new JLabel("Teams of schedule:");
        teams_of_schedule_field = new JTextField(15);


        // Добавляем компоненты в панель
        panel.add(competition);
        panel.add(competition_field);
        panel.add(date);
        panel.add(date_field);
        panel.add(track_of_schedule);
        panel.add(track_of_schedule_field);
        panel.add(teams_of_schedule);
        panel.add(teams_of_schedule_field);

        // Добавляем панель в окно
        frame.add(panel);
    }

    public void initAddNewCompetitionFrame(JFrame frame){
        logger.debug("Preparing UI for adding a new competition.");
        frame.setSize(400,125);

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10)); // Панель с GridLayout
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

        // Добавляем метки и текстовые поля
        JLabel competition_name = new JLabel("Competition name:");
        competition_name_field = new JTextField(15);


        // Добавляем компоненты в панель
        panel.add(competition_name);
        panel.add(competition_name_field);

        // Добавляем панель в окно
        frame.add(panel);
    }

    public void initAddNewTrackFrame(JFrame frame){
        logger.debug("Preparing UI for adding a new track.");
        frame.setSize(400,125);

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10)); // Панель с GridLayout
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

        // Добавляем метки и текстовые поля
        JLabel track_place = new JLabel("Track place:");
        track_place_field = new JTextField(15);
        JLabel track_winners = new JLabel("Track winners:");
        track_winners_field = new JTextField(15);


        // Добавляем компоненты в панель
        panel.add(track_place);
        panel.add(track_place_field);
        panel.add(track_winners);
        panel.add(track_winners_field);

        // Добавляем панель в окно
        frame.add(panel);
    }

    public void initAddNewTeamFrame(JFrame frame){
        logger.debug("Preparing UI for adding a new team.");
        frame.setSize(400,125);

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10)); // Панель с GridLayout
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

        // Добавляем метки и текстовые поля
        JLabel team_name = new JLabel("Team name:");
        team_name_field = new JTextField(15);


        // Добавляем компоненты в панель
        panel.add(team_name);
        panel.add(team_name_field);

        // Добавляем панель в окно
        frame.add(panel);
    }

    public void initAddNewRacerFrame(JFrame frame){
        logger.debug("Preparing UI for adding a new racer.");
        frame.setSize(400,200);
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10)); // Панель с GridLayout
        panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

        // Добавляем метки и текстовые поля
        JLabel name = new JLabel("First name:");
        name_field = new JTextField(15);
        JLabel last_name = new JLabel("Last name:");
        last_name_field = new JTextField(15);
        JLabel points = new JLabel("Points:");
        points_field = new JTextField(15);
        JLabel team = new JLabel("Team:");
        team_field = new JComboBox<>();
        team_field.setEditable(true);
        loadTeamsIntoComboBox(team_field);

        // Добавляем компоненты в панель
        panel.add(name);
        panel.add(name_field);
        panel.add(last_name);
        panel.add(last_name_field);
        panel.add(points);
        panel.add(points_field);
        panel.add(team);
        panel.add(team_field);

        // Добавляем панель в окно
        frame.add(panel);
    }

    private void loadTeamsIntoComboBox(JComboBox<String> comboBox) {
        try {
            // Получение списка команд из базы данных
            EntityManager em = emf.createEntityManager();

            // Выполняем запрос для получения всех команд
            List<Team> teams = em.createQuery("SELECT r FROM Team r", Team.class).getResultList();

            // Заполнение списка имен команд
            for (Team team : teams) {
                comboBox.addItem(team.getTeam_name());
            }
            em.close();

        } catch (Exception e) {
            logger.error("Error loading teams into combo box", e);
            JOptionPane.showMessageDialog(null, "Failed to load teams: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadTracksIntoComboBox(JComboBox<String> comboBox) {
        try {
            // Получение списка команд из базы данных
            EntityManager em = emf.createEntityManager();

            // Выполняем запрос для получения всех команд
            List<Track> tracks = em.createQuery("SELECT r FROM Track r", Track.class).getResultList();

            // Заполнение списка имен команд
            for (Track track : tracks) {
                comboBox.addItem(track.getTrack_place());
            }
            em.close();

        } catch (Exception e) {
            logger.error("Error loading tracks into combo box", e);
            JOptionPane.showMessageDialog(null, "Failed to load tracks: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCompetitionsIntoComboBox(JComboBox<String> comboBox) {
        try {
            // Получение списка команд из базы данных
            EntityManager em = emf.createEntityManager();

            // Выполняем запрос для получения всех команд
            List<Competition> competitions = em.createQuery("SELECT r FROM Competition r", Competition.class).getResultList();

            // Заполнение списка имен команд
            for (Competition competition : competitions) {
                comboBox.addItem(competition.getCompetition_name());
            }
            em.close();

        } catch (Exception e) {
            logger.error("Error loading competitions into combo box", e);
            JOptionPane.showMessageDialog(null, "Failed to load competitions: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public void initFrame(){
        raceList = new JFrame("Форсаж");
        raceList.setSize(1000, 400);
        raceList.setLocationRelativeTo(null);
        raceList.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void initFindTeamBtn(){
        findTeamBtn = new JButton("Найти команду");
        buttonDownPanel.add(findTeamBtn);

        findTeamBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Создаем новое окно
                JFrame frame = new JFrame("Поиск команды");
                logger.debug("Preparing UI for find team.");
                frame.setSize(400,125);

                JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10)); // Панель с GridLayout
                panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Отступы: 20 пикселей со всех сторон

                // Добавляем метки и текстовые поля
                JLabel team_find_name = new JLabel("Team name:");
                team_find_name_field = new JComboBox<>();

                team_find_name_field.setEditable(true);
                loadTeamsIntoComboBox(team_find_name_field);


                // Добавляем компоненты в панель
                panel.add(team_find_name);
                panel.add(team_find_name_field);
                // Добавляем панель в окно
                frame.add(panel);

                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                initAddSaveAddBtnForFindTeam(frame);
            }
        });
    }

    public void initAddSaveAddBtnForFindTeam(JFrame frame) {
        saveTeamBtn = new JButton("Сохранить");
        saveTeamBtn.setPreferredSize(new Dimension(10, 30));
        frame.add(saveTeamBtn, BorderLayout.SOUTH);

        saveTeamBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    addData = new Object[]{
                            team_find_name_field.getEditor().getItem().toString(),
                    };
                    DataValidator.validator_add_data_empty(addData);
                    DataValidator.validator_add_data_incorrect(addData, condition,30, columnnNamesTeams);

                    columnnNamesRacers = new String[]{"racer_id", "racer_name", "racer_last_name", "racer_point", "racer_team"};
                    Object[][] Racers = getDataRacersByTeam(team_find_name_field.getEditor().getItem().toString());
                    JTable team_table= showTable(columnnNamesRacers, Racers);
                    initTeamFrame(team_table);

                    logger.debug("Data for find searched");
                } catch (EmptyString | IncorrectInput | DontExistData ex) {
                    logger.error("Failed to find data: " + ex.getMessage());
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
                logger.info("Data found");
            }
        });
    }

    public void initTeamFrame(JTable table) {
        // Создаем окно (JFrame)
        JFrame frame = new JFrame("Таблица команды");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 400);

        // Создаем JTable с переданными данными
        table.setFillsViewportHeight(true); // Заполняет всю доступную область

        // Оборачиваем таблицу в JScrollPane для поддержки прокрутки
        JScrollPane scrollPane = new JScrollPane(table);

        // Добавляем JScrollPane с таблицей в окно
        frame.add(scrollPane, BorderLayout.CENTER);

        // Центрируем окно на экране
        frame.setLocationRelativeTo(null);

        // Делаем окно видимым
        frame.setVisible(true);
    }


    public void initTable(){
        MainPanel = new JPanel(new GridLayout(0, 1));
        table = checkCondition(condition);
        TableScrollPane = new JScrollPane(table);

        MainPanel.add(TableScrollPane);
        raceList.add(MainPanel);

        updateTable(condition, TableScrollPane);

        buttonDownPanel = new JPanel();
        raceList.add(buttonDownPanel, BorderLayout.SOUTH);

        addNewBtn = new JButton("Добавить");
        buttonDownPanel.add(addNewBtn, BorderLayout.WEST);

        editBtn = new JButton("Редактировать");
        buttonDownPanel.add(editBtn);

        deleteBtn = new JButton("Удалить");
        buttonDownPanel.add(deleteBtn);
        logger.info(condition);
    }

    public void initButtons(){
        buttonsPane = new JPanel(new GridLayout(0, 1));
        buttonsPane.setPreferredSize(new Dimension(300, 350));

        racers = new JButton("Гонщики");
        teams = new JButton("Команды");
        tracks = new JButton("Трассы");
        schedules = new JButton("Расписание");
        competitions = new JButton("Соревнования");

        // добавляем кнопки на панель
        buttonsPane.add(schedules);
        buttonsPane.add(competitions);
        buttonsPane.add(racers);
        buttonsPane.add(teams);
        buttonsPane.add(tracks);

        raceList.add(buttonsPane, BorderLayout.WEST);
    }

    public void initIcon(){
        // Загрузка исходного изображения
        originalSaveIcon = new ImageIcon("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\img\\save.png");
        originalXmlIcon = new ImageIcon("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\img\\xml_ico.png");
        // Изменение размера изображения до 20x20 (например)
        scaledSaveImage = originalSaveIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        scaledXmlImage = originalXmlIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);

        // Создание новой иконки с измененным размером
        scaledSaveIcon = new ImageIcon(scaledSaveImage);
        scaledXmlIcon = new ImageIcon(scaledXmlImage);
    }

    public void initToolBar(){
        //Инициализация панели инструментов
        toolBar = new JToolBar("Панель инструментов");

        saveButtonPanel = new JPanel();
        saveButtonPanel.setLayout(new BoxLayout(saveButtonPanel, BoxLayout.X_AXIS));
        saveButtonPanel.setPreferredSize(new Dimension(150, 30)); // Задаем размеры панели

        initIcon();

        saveData = new JButton(scaledSaveIcon);
        loadDataFromXmlBtn = new JButton(scaledXmlIcon);
        saveButtonPanel.add(saveData); // Помещаем кнопку на панель
        saveButtonPanel.add(loadDataFromXmlBtn);
        toolBar.add(saveButtonPanel);

        raceList.add(toolBar, BorderLayout.NORTH);
    }

    public void initElements(){
        initFrame();
        initToolBar();
        initButtons();
        initTable();
        initListener();
    }


    public void show() {
        initElements();
        raceList.setVisible(true);
    }

    public JTable showTable(String[] columnNames, Object[][] data) {
        JTable table = new JTable(data, columnNames);
        return table;
    }

    private void addMouseListenerToTable(JTable table) {
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int selectedRow = table.getSelectedRow(); // Индекс выбранной строки
                int idColumnIndex = 0; // Предположим, что id находится в первом столбце (индекс 0)

                if (selectedRow >= 0) {
                    Object id = table.getValueAt(selectedRow, idColumnIndex); // Получаем значение id
                    intId = Integer.parseInt(id.toString());
                    logger.info("ID"+intId);
                }
                logger.info("Number of row wrote");
            }
        });
    }

    public void addRacer(String name, String last_name, int points, String team_field) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Racer rc = new Racer();
        rc.setRacer_name(name);
        rc.setRacer_last_name(last_name);
        rc.setRacer_point(points);

        try {
            // Поиск команды по имени с помощью JPQL-запроса
            Team tm = em.createQuery("SELECT t FROM Team t WHERE t.team_name = :teamName", Team.class)
                    .setParameter("teamName", team_field)
                    .getSingleResult();
            // Если команда найдена, установить ее в Racer
            rc.setRacer_team(tm);
            // Сохранение Racer в базе данных
            em.persist(rc);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new DontExistData("Команды " + team_field + " не существует");
        } finally {
            em.close();
        }
    }

    public void editRacer(int Id, String name, String last_name, int points, String team_field) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Racer rc = getRacerById(Id);

        rc.setRacer_name(name);
        rc.setRacer_last_name(last_name);
        rc.setRacer_point(points);

        try {
            // Поиск команды по имени с помощью JPQL-запроса
            Team tm = em.createQuery("SELECT t FROM Team t WHERE t.team_name = :teamName", Team.class)
                    .setParameter("teamName", team_field)
                    .getSingleResult();
            // Если команда найдена, установить ее в Racer
            rc.setRacer_team(tm);
            logger.info("Team: "+tm.getTeam_name());
            // Сохранение Racer в базе данных
            em.merge(rc);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new DontExistData("Команды " + team_field + " не существует");
        } finally {
            em.close();
        }
    }

    public void addTeam(String name){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Team tm = new Team();
        tm.setTeam_name(name);
        em.persist(tm);
        em.getTransaction().commit();
        em.close();
    }

    public void editTeam(int id, String name){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Team tm = em.find(Team.class, id);
        tm.setTeam_name(name);
        em.merge(tm);
        em.getTransaction().commit();
        em.close();
    }

    public void editTrack(int id, String place, List<String> racerNames) throws DontExistData {

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        try {
            // Получаем трек по ID
            Track tk = getTrackById(id);
            tk.setTrack_place(place);

            // Удаляем существующие записи в таблице track_racer для текущего трека
            String deleteQuery = "DELETE FROM track_racer WHERE track_id = :trackId";
            em.createNativeQuery(deleteQuery)
                    .setParameter("trackId", tk.getTrack_id())
                    .executeUpdate();

            // Получаем список гонщиков по именам
            List<Racer> racers = new ArrayList<>();
            for (String racerName : racerNames) {
                Racer racer = em.createQuery("SELECT t FROM Racer t WHERE t.racer_last_name = :racerName", Racer.class)
                        .setParameter("racerName", racerName)
                        .getResultStream()
                        .findFirst()
                        .orElseThrow(() -> new DontExistData("Гонщика " + racerName + " не существует"));
                racers.add(racer);
            }

            // Добавляем новые записи в таблицу track_racer с порядковыми индексами
            for (int i = 0; i < racers.size(); i++) {
                Racer racer = racers.get(i);
                String insertQuery = "INSERT INTO track_racer (track_id, racer_id, order_index) VALUES (?, ?, ?)";
                em.createNativeQuery(insertQuery)
                        .setParameter(1, tk.getTrack_id())
                        .setParameter(2, racer.getRacer_id())
                        .setParameter(3, i)  // Порядковый индекс
                        .executeUpdate();
            }

            // Обновляем список победителей трека
            tk.setTrack_winners(racers);

            // Сохраняем изменения в сущности Track
            em.merge(tk);

            // Подтверждаем транзакцию
            em.getTransaction().commit();

        } catch (DontExistData e) {
            // Если гонщик не найден, откатываем транзакцию и выбрасываем исключение дальше
            em.getTransaction().rollback();
            throw e;
        } catch (Exception e) {
            // Если произошла другая ошибка, откатываем транзакцию и выбрасываем общее исключение
            em.getTransaction().rollback();
            throw new RuntimeException("Error while editing track: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }



    public void editCompetition(int id, String competition_name){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Competition cn = em.find(Competition.class, id);
        cn.setCompetition_name(competition_name);
        em.merge(cn);
        em.getTransaction().commit();
        em.close();
    }

    public void editSchedule(int id, String competitionName, String date, String trackName, List<String> teamNames) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        try {
            // Получение Schedule по ID
            Schedule schedule = getScheduleById(id);
            schedule.setDate(LocalDate.parse(date)); // Преобразование строки даты в объект LocalDate

            // Получение Competition
            Competition cm = em.createQuery("SELECT t FROM Competition t WHERE t.competition_name = :competitionName", Competition.class)
                    .setParameter("competitionName", competitionName)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new DontExistData("Соревнование " + competitionName + " не существует"));
            schedule.setCompetition(cm);

            // Получение Track
            Track tk = em.createQuery("SELECT t FROM Track t WHERE t.track_place = :trackName", Track.class)
                    .setParameter("trackName", trackName)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new DontExistData("Трек " + trackName + " не существует"));
            schedule.setTrack_of_schedule(tk);

            // Получаем команды и добавляем их в расписание
            List<Team> teams = new ArrayList<>();
            for (String teamName : teamNames) {
                Team team = em.createQuery("SELECT t FROM Team t WHERE t.team_name = :teamName", Team.class)
                        .setParameter("teamName", teamName)
                        .getResultStream()
                        .findFirst()
                        .orElseThrow(() -> new DontExistData("Команда " + teamName + " не существует"));
                teams.add(team);
            }

            // Устанавливаем команды в расписание
            schedule.setTeams_of_schedule(teams);

            // Сохраняем расписание в базе данных
            em.merge(schedule);
            em.getTransaction().commit();

        } catch (DontExistData e) {
            // Откатываем транзакцию и пробрасываем исключение с конкретным сообщением
            em.getTransaction().rollback();
            throw e;
        } catch (Exception e) {
            // Обрабатываем общие исключения
            em.getTransaction().rollback();
            throw new RuntimeException("Ошибка при редактировании расписания: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }




    public void addTrack(String place, List<String> racerNames) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        try {
            // Создаем новый трек
            Track tk = new Track();
            tk.setTrack_place(place);

            // Получаем список гонщиков и добавляем их в трек
            List<Racer> racers = new ArrayList<>();
            for (String racerName : racerNames) {
                Racer racer = em.createQuery("SELECT t FROM Racer t WHERE t.racer_last_name = :racerName", Racer.class)
                        .setParameter("racerName", racerName)
                        .getResultStream()
                        .findFirst()
                        .orElseThrow(() -> new DontExistData("Гонщика " + racerName + " не существует"));
                racers.add(racer);
            }

            // Устанавливаем победителей трека
            tk.setTrack_winners(racers);

            // Сохраняем трек в базе данных
            em.persist(tk);

            // Подтверждаем транзакцию
            em.getTransaction().commit();

        } catch (DontExistData e) {
            // Откатываем транзакцию и пробрасываем исключение с сообщением
            em.getTransaction().rollback();
            throw e;
        } catch (Exception e) {
            // Обрабатываем общие исключения
            em.getTransaction().rollback();
            throw new RuntimeException("Ошибка при добавлении трека: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }


    public void addCompetition(String name){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Competition ct = new Competition();
        ct.setCompetition_name(name);
        em.persist(ct);
        em.getTransaction().commit();
        em.close();
    }

    public void addSchedule(String competitionName, String date, String trackName, List<String> teamNames) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        try {
            // Создаем новое расписание
            Schedule schedule = new Schedule();
            schedule.setDate(LocalDate.parse(date)); // Преобразование строки даты в объект LocalDate

            // Получение Competition
            Competition cm = em.createQuery("SELECT t FROM Competition t WHERE t.competition_name = :competitionName", Competition.class)
                    .setParameter("competitionName", competitionName)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new DontExistData("Соревнование " + competitionName + " не существует"));
            schedule.setCompetition(cm);

            // Получение Track
            Track tk = em.createQuery("SELECT t FROM Track t WHERE t.track_place = :trackName", Track.class)
                    .setParameter("trackName", trackName)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new DontExistData("Трек " + trackName + " не существует"));
            schedule.setTrack_of_schedule(tk);

            // Сохраняем расписание в базе данных
            em.persist(schedule);
            em.flush(); // Генерация ID для schedule

            // Получаем команды и добавляем их в расписание
            List<Team> teams = new ArrayList<>();
            for (String teamName : teamNames) {
                Team team = em.createQuery("SELECT t FROM Team t WHERE t.team_name = :teamName", Team.class)
                        .setParameter("teamName", teamName)
                        .getResultStream()
                        .findFirst()
                        .orElseThrow(() -> new DontExistData("Команда " + teamName + " не существует"));
                teams.add(team);
            }

            schedule.setTeams_of_schedule(teams);

            // Вставка данных в промежуточную таблицу
            for (Team team : teams) {
                // Проверяем, существует ли уже запись в таблице team_schedule для этой пары (schedule_id, team_id)
                String countQuery = "SELECT COUNT(*) FROM team_schedule WHERE schedule_id = :scheduleId AND team_id = :teamId";
                Long count = ((Number) em.createNativeQuery(countQuery)
                        .setParameter("scheduleId", schedule.getSchedule_id())
                        .setParameter("teamId", team.getTeam_id())
                        .getSingleResult()).longValue();

                // Если записи нет, добавляем в таблицу
                if (count == 0) {
                    String insertQuery = "INSERT INTO team_schedule (schedule_id, team_id) VALUES (?, ?)";
                    em.createNativeQuery(insertQuery)
                            .setParameter(1, schedule.getSchedule_id())  // Используем schedule_id из сущности
                            .setParameter(2, team.getTeam_id())          // Используем team_id из сущности
                            .executeUpdate();
                }
            }

            // Подтверждаем транзакцию
            em.getTransaction().commit();

        } catch (DontExistData e) {
            // Откатываем транзакцию и пробрасываем исключение с конкретным сообщением
            em.getTransaction().rollback();
            throw e;
        } catch (Exception e) {
            // Обрабатываем общие исключения
            em.getTransaction().rollback();
            throw new RuntimeException("Ошибка при добавлении расписания: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }



    public JTable checkCondition(String condition){
        EntityManager em = emf.createEntityManager();

        //intId=0;
        columnnNamesRacers = new String[]{"racer_id", "racer_name", "racer_last_name", "racer_point", "racer_team"};
        columnnNamesTeams = new String[]{"team_id", "team_name"};
        columnnNamesCompetitions = new String[]{"competition_id", "competition_name"};
        columnnNamesSchedules = new String[]{"schedule_id", "competition", "date", "track", "teams_of_schedule"};
        columnnNamesTracks = new String[]{"track_id", "track_name", "track_winners"};
        if (xml){
            if (condition.equals("racers")){
                return showTable(columnnNamesRacers, getDataXml(condition));
            }
            else if (condition.equals("teams")) {
                return showTable(columnnNamesTeams, getDataXml(condition));
            }
            else if (condition.equals("competitions")) {
                return showTable(columnnNamesCompetitions, getDataXml(condition));
            }
            else if (condition.equals("tracks")) {
                return showTable(columnnNamesTracks, getDataXml(condition));
            }
            else if (condition.equals("schedules")) {
                return showTable(columnnNamesSchedules, getDataXml(condition));
            }
        }
        else{
            if (condition.equals("racers")){
                return showTable(columnnNamesRacers, getData(condition));
            }
            else if (condition.equals("teams")) {
                return showTable(columnnNamesTeams, getData(condition));
            }
            else if (condition.equals("competitions")) {
                return showTable(columnnNamesCompetitions, getData(condition));
            }
            else if (condition.equals("tracks")) {
                return showTable(columnnNamesTracks, getData(condition));
            }
            else if (condition.equals("schedules")) {
                return showTable(columnnNamesSchedules, getData(condition));
            }
        }
        return null;
    }

    public void updateBtnDownPanel(String condition) {
        if (findTeamBtn != null) {
            buttonDownPanel.remove(findTeamBtn);
        }
        if ("teams".equals(condition)) { // Проверка условия безопасным способом
                initFindTeamBtn();
        }
            buttonDownPanel.revalidate();
            buttonDownPanel.repaint();
    }


    public void updateTable(String condition, JScrollPane scrollPane) {
        table = checkCondition(condition); // Получаем новую таблицу
        scrollPane.setViewportView(table); // Обновляем содержимое JScrollPane новой таблицей
        scrollPane.revalidate(); // Перерисовываем интерфейс
        scrollPane.repaint(); // Перерисовываем компоненты
        addMouseListenerToTable(table);
    }

    public Object[][] getDataRacersByTeam(String teamName) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        List<Racer> racers;

        try {
            // Выполняем параметризованный запрос для получения гонщиков конкретной команды
            racers = em.createQuery(
                            "SELECT r FROM Racer r WHERE r.racer_team.team_name = :teamName", Racer.class)
                    .setParameter("teamName", teamName)
                    .getResultList();

            // Проверяем, существует ли команда (список пуст)
            if (racers.isEmpty()) {
                throw new DontExistData("Команда " + teamName + " не существует");
            }

            // Сортируем гонщиков по фамилии
            racers.sort(Comparator.comparing(Racer::getRacer_last_name));

            // Преобразуем List<Racer> в Object[][]
            Object[][] dataRacers = new Object[racers.size()][5];

            for (int i = 0; i < racers.size(); i++) {
                Racer racer = racers.get(i);
                dataRacers[i][0] = racer.getRacer_id();
                dataRacers[i][1] = racer.getRacer_name();
                dataRacers[i][2] = racer.getRacer_last_name();
                dataRacers[i][3] = racer.getRacer_point();
                dataRacers[i][4] = racer.getRacer_team().getTeam_name();
            }

            return dataRacers;

        } finally {
            em.close(); // Закрываем EntityManager в блоке finally
        }
    }



    public Object[][] getDataRacers(){

        EntityManager em = emf.createEntityManager();

        // Выполняем запрос для получения всех гонщиков
        List<Racer> racers = em.createQuery("SELECT r FROM Racer r", Racer.class).getResultList();
        racers.sort(Comparator.comparing((Racer r) -> r.getRacer_team().getTeam_name())
                .thenComparing(Racer::getRacer_last_name));
        // Преобразуем List<Racer> в Object[][]
        Object[][] dataRacers = new Object[racers.size()][5];

        for (int i = 0; i < racers.size(); i++) {
            Racer racer = racers.get(i);
            dataRacers[i][0] = racer.getRacer_id();
            dataRacers[i][1] = racer.getRacer_name();
            dataRacers[i][2] = racer.getRacer_last_name();
            dataRacers[i][3] = racer.getRacer_point();
            dataRacers[i][4] = racer.getRacer_team().getTeam_name();
        }
        em.close();
        return dataRacers;
    }

    public static Racer getRacerById(int id) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        Racer racer = em.find(Racer.class, id);
        if (racer == null) {
            logger.error("Racer with ID " + id + " does not exist.");
            throw new DontExistData();
        }
        em.close();
        return racer;
    }

    public static Team getTeamById(int id) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        Team team = em.find(Team.class, id);
        if (team == null) {
            logger.error("Team with ID " + id + " does not exist.");
            throw new DontExistData();
        }
        em.close();
        return team;
    }

    public static Track getTrackById(int id) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        Track track = em.find(Track.class, id);
        if (track == null) {
            logger.error("Track with ID " + id + " does not exist.");
            throw new DontExistData();
        }
        em.close();
        return track;
    }

    public static Competition getCompetitionById(int id) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        Competition competition = em.find(Competition.class, id);
        if (competition == null) {
            logger.error("Competition with ID " + id + " does not exist.");
            throw new DontExistData();
        }
        em.close();
        return competition;
    }

    public Schedule getScheduleById(int scheduleId) throws DontExistData {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT s FROM Schedule s LEFT JOIN FETCH s.teams_of_schedule WHERE s.schedule_id = :id",
                            Schedule.class)
                    .setParameter("id", scheduleId)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new DontExistData("Расписание с ID " + scheduleId + " не найдено."));
        } finally {
            em.close();
        }
    }



    public Object[][] getDataTeams(){

        EntityManager em = emf.createEntityManager();

        // Выполняем запрос для получения всех гонщиков
        List<Team> teams = em.createQuery("SELECT r FROM Team r", Team.class).getResultList();

        // Преобразуем List<Racer> в Object[][]
        Object[][] dataTeams = new Object[teams.size()][2];

        for (int i = 0; i < teams.size(); i++) {
            Team team = teams.get(i);
            dataTeams[i][0] = team.getTeam_id();
            dataTeams[i][1] = team.getTeam_name();
        }
        em.close();
        return dataTeams;
    }

    public Object[][] getDataTracks() {
        EntityManager em = emf.createEntityManager();
        List<Track> tracks = em.createQuery("SELECT r FROM Track r", Track.class).getResultList();

        Object[][] dataTracks = new Object[tracks.size()][3];

        for (int i = 0; i < tracks.size(); i++) {
            Track track = tracks.get(i);
            dataTracks[i][0] = track.getTrack_id();
            dataTracks[i][1] = track.getTrack_place();

            List<Racer> racers = track.getTrack_winners();
            if (racers != null) {
                dataTracks[i][2] = racers.stream()
                        .filter(Objects::nonNull) // Удаляем null-элементы
                        .map(r -> r.getRacer_last_name() != null ? r.getRacer_last_name() : "Unknown Racer")
                        .collect(Collectors.joining(", "));
            } else {
                dataTracks[i][2] = "No Racers";
            }
        }
        em.close();
        return dataTracks;
    }


    public Object[][] getDataCompetitions(){

        EntityManager em = emf.createEntityManager();

        // Выполняем запрос для получения всех гонщиков
        List<Competition> competitions = em.createQuery("SELECT r FROM Competition r", Competition.class).getResultList();

        // Преобразуем List<Racer> в Object[][]
        Object[][] dataCompetitions = new Object[competitions.size()][2];

        for (int i = 0; i < competitions.size(); i++) {
            Competition competition = competitions.get(i);
            dataCompetitions[i][0] = competition.getCompetition_id();
            dataCompetitions[i][1] = competition.getCompetition_name();
        }
        em.close();
        return dataCompetitions;
    }

    public Object[][] getDataSchedules() {
        EntityManager em = emf.createEntityManager();

        // Выполняем запрос для получения всех расписаний
        List<Schedule> schedules = em.createQuery("SELECT r FROM Schedule r", Schedule.class).getResultList();

        // Преобразуем List<Schedule> в Object[][]
        Object[][] dataSchedules = new Object[schedules.size()][5];

        for (int i = 0; i < schedules.size(); i++) {
            Schedule schedule = schedules.get(i);
            dataSchedules[i][0] = schedule.getSchedule_id();
            dataSchedules[i][1] = schedule.getCompetition().getCompetition_name();
            dataSchedules[i][2] = schedule.getDate();
            dataSchedules[i][3] = schedule.getTrack_of_schedule().getTrack_place();

            // Преобразуем список команд в строку
            List<Team> teams = schedule.getTeams_of_schedule();
            if (teams != null) {
                dataSchedules[i][4] = teams.stream()
                        .map(Team::getTeam_name) // Преобразуем каждую команду в её имя
                        .collect(Collectors.joining(", ")); // Объединяем имена в одну строку через запятую
            } else {
                dataSchedules[i][4] = "No Teams"; // Обработка случая, когда список команд равен null
            }
        }
        em.close();
        return dataSchedules;
    }

    public void deleteData(String condition, int ID) throws NullDeleteString {
        EntityManager em = emf.createEntityManager();

        if (ID == 0) {
            throw new NullDeleteString();
        }

        em.getTransaction().begin(); // Начинаем транзакцию
        try {
            if (condition.equals("racers")) {
                Racer racer = em.find(Racer.class, ID);
                if (racer != null) em.remove(racer);

            } else if (condition.equals("teams")) {
                Team team = em.find(Team.class, ID);
                if (team != null) em.remove(team);

            } else if (condition.equals("tracks")) {
                Track track = em.find(Track.class, ID);
                if (track != null) em.remove(track);

            } else if (condition.equals("competitions")) {
                Competition competition = em.find(Competition.class, ID);
                if (competition != null) em.remove(competition);

            } else if (condition.equals("schedules")) {
                Schedule schedule = em.find(Schedule.class, ID);
                if (schedule != null) em.remove(schedule);
            }

            em.getTransaction().commit(); // Подтверждаем изменения
        } catch (Exception ex) {
            em.getTransaction().rollback(); // Откатываем транзакцию при ошибке
            throw new RuntimeException("Error during deletion: " + ex.getMessage(), ex);
        } finally {
            em.close(); // Закрываем EntityManager
        }
    }

    public void editData(String condition, int ID) throws NullDeleteString {
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin(); // Начинаем транзакцию
        try {

            if (ID == 0) {
                throw new NullDeleteString();
            }

            if (condition.equals("racers")) {
                Racer racer = getRacerById(intId);
                if (racer != null) em.remove(racer);

            } else if (condition.equals("teams")) {
                Team team = getTeamById(intId);
                if (team != null) em.remove(team);

            } else if (condition.equals("tracks")) {
                Track track = em.find(Track.class, ID);
                if (track != null) em.remove(track);

            } else if (condition.equals("competitions")) {
                Competition competition = em.find(Competition.class, ID);
                if (competition != null) em.remove(competition);

            } else if (condition.equals("schedules")) {
                Schedule schedule = em.find(Schedule.class, ID);
                if (schedule != null) em.remove(schedule);
            }

            em.getTransaction().commit(); // Подтверждаем изменения
        } catch (NullDeleteString | DontExistData ex) {
            em.getTransaction().rollback(); // Откатываем транзакцию при ошибке
            //throw new NullDeleteString();
        } finally {
            em.close(); // Закрываем EntityManager
        }
    }


    public Object[][] getData(String condition){
        if (condition.equals("racers")){
            return getDataRacers();
        }
        else if (condition.equals("teams")) {
            return getDataTeams();
        }
        else if (condition.equals("competitions")) {
            return getDataCompetitions();
        }
        else if (condition.equals("tracks")) {
            return getDataTracks();
        }
        else if (condition.equals("schedules")) {
            return getDataSchedules();
        }
        return new Object[0][];
    }

    public Object[][] getDataXml(String condition){

        if (condition.equals("racers")){
            String[] racerElements = {"racer_id", "racer_name", "racer_last_name", "racer_points", "racer_team"};
            return loadDataFromXml("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml", "racer", racerElements);
        }
        else if (condition.equals("teams")) {
            String[] teamElements = {"team_id", "team_name"};
            return loadDataFromXml("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml", "team", teamElements);
        }
        else if (condition.equals("competitions")) {
            String[] competitionElements = {"competition_id", "competition_name"};
            return loadDataFromXml("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml", "competition", competitionElements);
        }
        else if (condition.equals("tracks")) {
            String[] trackElements = {"track_id", "track_place", "track_winners"};

            return loadDataFromXml("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml", "track", trackElements);
        }
        else if (condition.equals("schedules")) {
            String[] scheduleElements = {"schedule_id", "competition", "date", "track", "teams_of_schedule"};

            return loadDataFromXml("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml", "schedule", scheduleElements);
        }
        return new Object[0][];
    }

    public void saveAllDataToXml() {
        try {
            // Инициализация документа
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Создание корневого элемента racelist
            Node racelist = doc.createElement("racelist");
            doc.appendChild(racelist);

            // Добавление данных о гонщиках (racers)
            Object[][] Racers = getDataRacers();
            Element racersElement = doc.createElement("racers");
            racelist.appendChild(racersElement);

            for (int i = 0; i < Racers.length; i++) {
                Element racer = doc.createElement("racer");
                racersElement.appendChild(racer);
                racer.setAttribute("racer_id", String.valueOf(Racers[i][0]));
                racer.setAttribute("racer_name", String.valueOf(Racers[i][1]));
                racer.setAttribute("racer_last_name", String.valueOf(Racers[i][2]));
                racer.setAttribute("racer_points", String.valueOf(Racers[i][3]));
                racer.setAttribute("racer_team", String.valueOf(Racers[i][4]));
            }

            // Добавление данных о командах (teams)
            Object[][] Teams = getDataTeams();
            Element teamsElement = doc.createElement("teams");
            racelist.appendChild(teamsElement);

            for (int i = 0; i < Teams.length; i++) {
                Element team = doc.createElement("team");
                teamsElement.appendChild(team);
                team.setAttribute("team_id", String.valueOf(Teams[i][0]));
                team.setAttribute("team_name", String.valueOf(Teams[i][1]));
            }

            // Добавление данных о треках (tracks)
            Object[][] Tracks = getDataTracks(); // Предположим, есть такая функция
            Element tracksElement = doc.createElement("tracks");
            racelist.appendChild(tracksElement);

            for (int i = 0; i < Tracks.length; i++) {
                Element track = doc.createElement("track");
                tracksElement.appendChild(track);
                track.setAttribute("track_id", String.valueOf(Tracks[i][0]));
                track.setAttribute("track_place", String.valueOf(Tracks[i][1]));
                track.setAttribute("track_winners", String.valueOf(Tracks[i][2]));
            }

            // Добавление данных о соревнованиях (competitions)
            Object[][] Competitions = getDataCompetitions(); // Предположим, есть такая функция
            Element competitionsElement = doc.createElement("competitions");
            racelist.appendChild(competitionsElement);

            for (int i = 0; i < Competitions.length; i++) {
                Element competition = doc.createElement("competition");
                competitionsElement.appendChild(competition);
                competition.setAttribute("competition_id", String.valueOf(Competitions[i][0]));
                competition.setAttribute("competition_name", String.valueOf(Competitions[i][1]));
            }

            // Добавление данных о расписаниях (schedules)
            Object[][] Schedules = getDataSchedules(); // Предположим, есть такая функция
            Element schedulesElement = doc.createElement("schedules");
            racelist.appendChild(schedulesElement);

            for (int i = 0; i < Schedules.length; i++) {
                Element schedule = doc.createElement("schedule");
                schedulesElement.appendChild(schedule);
                schedule.setAttribute("schedule_id", String.valueOf(Schedules[i][0]));
                schedule.setAttribute("competition", String.valueOf(Schedules[i][1]));
                schedule.setAttribute("date", String.valueOf(Schedules[i][2]));
                schedule.setAttribute("track", String.valueOf(Schedules[i][3]));
                schedule.setAttribute("teams_of_schedule", String.valueOf(Schedules[i][4]));
            }

            // Сохранение всего документа в XML файл
            Transformer trans = TransformerFactory.newInstance().newTransformer();
            trans.setOutputProperty(OutputKeys.INDENT, "yes"); // Читаемое форматирование XML

            try (FileWriter fw = new FileWriter("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race_all_data.xml")) {
                trans.transform(new DOMSource(doc), new StreamResult(fw));
            }
            saveRacersXml();
            print_pdf("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.xml", "/racelist/race", "C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.jrxml", "C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.pdf");

        } catch (ParserConfigurationException | TransformerException | IOException e) {
            e.printStackTrace();
        }
    }

    public Object[][] loadDataFromXml(String filePath, String elementName, String[] childElements) {
        try {
            // Считываем XML документ
            File xmlFile = new File(filePath);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            // Находим все элементы, соответствующие текущему имени (например, "racer", "team" и т.д.)
            NodeList nodeList = document.getElementsByTagName(elementName);

            // Создаем массив для хранения данных
            Object[][] data = new Object[nodeList.getLength()][childElements.length];

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    // Для каждого дочернего элемента, извлекаем значение и заполняем массив
                    for (int j = 0; j < childElements.length; j++) {
                        String value = getElementValue(element, childElements[j]);

                        // Проверка на пустое значение и замена его на null или пустую строку
                        data[i][j] = (value != null && !value.isEmpty()) ? value : null;
                    }
                }
            }

            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }


    // Метод для извлечения значения дочернего элемента по имени
    private String getElementValue(Element element, String tagName) {
        // Попробуем сначала найти значение атрибута
        if (element.hasAttribute(tagName)) {
            return element.getAttribute(tagName).trim();
        }

        // Если это не атрибут, ищем как вложенный тег
        NodeList nodeList = element.getElementsByTagName(tagName);
        if (nodeList.getLength() > 0) {
            Node node = nodeList.item(0);
            return node.getTextContent().trim();
        }

        // Если ни атрибут, ни тег не найден, возвращаем пустую строку
        return "";
    }







    /*
    public void saveXml(String condition){
        if (condition.equals("racers")){
            saveRacersXml();
        } else if (condition.equals("teams")) {
            saveTeamsXml();
        } else if (condition.equals("tracks")) {
            //saveTracksXml();
        } else if (condition.equals("competitions")) {
            //saveCompetitionsXml();
        } else if (condition.equals("schedules")) {
            //saveSchedulesXml();
        }
        print_pdf("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.xml", "/racelist/race", "C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.jrxml", "C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.pdf");
    }
     */

    public void saveRacersXml() {
        try {
            // Инициализация документа
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Создание корневого элемента racelist и добавление его в документ
            Node racelist = doc.createElement("racelist");
            doc.appendChild(racelist);

            // Создание дочерних элементов race и присвоение значений атрибутам
            Object [][] Racers= getDataRacers();

            for (int i = 0; i < Racers.length; i++) {
                Element race = doc.createElement("race");
                racelist.appendChild(race);
                race.setAttribute("racer_id", String.valueOf(Racers[i][0]));
                race.setAttribute("racer_name", String.valueOf(Racers[i][1]));
                race.setAttribute("racer_last_name", String.valueOf(Racers[i][2]));
                race.setAttribute("racer_points", String.valueOf(Racers[i][3]));
            }

            // Создание преобразователя документа
            Transformer trans = TransformerFactory.newInstance().newTransformer();

            // Используем try-with-resources для автоматического закрытия FileWriter
            try (FileWriter fw = new FileWriter("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\race.xml")) {

                trans.transform(new DOMSource(doc), new StreamResult(fw));
            }
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (TransformerException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveTeamsXml() {
        try {
            // Инициализация документа
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Создание корневого элемента teamlist и добавление его в документ
            Node teamlist = doc.createElement("teamlist");
            doc.appendChild(teamlist);

            // Создание дочерних элементов race и присвоение значений атрибутам
            Object [][] Teams= getDataTeams();

            for (int i = 0; i < Teams.length; i++) {
                Element race = doc.createElement("team");
                teamlist.appendChild(race);
                race.setAttribute("team_id", String.valueOf(Teams[i][0]));
                race.setAttribute("team_name", String.valueOf(Teams[i][1]));
            }

            // Создание преобразователя документа
            Transformer trans = TransformerFactory.newInstance().newTransformer();

            // Используем try-with-resources для автоматического закрытия FileWriter
            try (FileWriter fw = new FileWriter("C:\\Learning\\Coding\\Java\\race\\src\\main\\java\\org\\race\\team.xml")) {

                trans.transform(new DOMSource(doc), new StreamResult(fw));
            }
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (TransformerException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void print_pdf(String datasource, String xpath, String template, String resultPath) {
        try {
            // Указание источника XML-данных
            JRDataSource ds = new JRXmlDataSource(datasource, xpath);

            // Компиляция отчета на базе шаблона
            JasperReport jasperReport = JasperCompileManager.compileReport(template);

            // Заполнение отчета данными
            JasperPrint print = JasperFillManager.fillReport(jasperReport, new HashMap<String, Object>(), ds);

            // Определение формата экспорта на основе расширения файла
            if (resultPath.toLowerCase().endsWith("pdf")) {
                // Экспорт в формат PDF
                JRPdfExporter exporter = new JRPdfExporter();
                exporter.setExporterInput(new SimpleExporterInput(print));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(resultPath));
                exporter.exportReport();
            } else {
                /*
                // Экспорт в формат HTML
                JRHtmlExporter exporter = new JRHtmlExporter();
                exporter.setExporterInput(new SimpleExporterInput(print));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(resultPath));
                exporter.exportReport();
                 */
            }
        } catch (JRException e) {
            e.printStackTrace(); // Логирование ошибки
        }
    }

    public static void shutdown() {
        if (emf != null) {
            emf.close();
        }
    }

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("race_persistence");
        // Создание и отображение экранной формы
        new AppNew().show();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Shutting down EntityManagerFactory...");
            shutdown();
        }));

    }
}