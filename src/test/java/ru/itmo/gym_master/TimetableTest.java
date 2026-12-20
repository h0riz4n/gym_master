package ru.itmo.gym_master;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import ru.itmo.gym_master.model.Coach;
import ru.itmo.gym_master.model.Group;
import ru.itmo.gym_master.model.TimeOfDay;
import ru.itmo.gym_master.model.TrainingSession;
import ru.itmo.gym_master.model.enums.Age;
import ru.itmo.gym_master.model.enums.DayOfWeek;
import ru.itmo.gym_master.service.Timetable;

class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession session = new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        assertEquals(List.of(session), timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY));
        assertEquals(List.of(), timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession thursdayAdult = new TrainingSession(adultGroup, coach, DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        TrainingSession mondayChild = new TrainingSession(childGroup, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChild = new TrainingSession(childGroup, coach, DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChild = new TrainingSession(childGroup, coach, DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(thursdayAdult);
        timetable.addNewTrainingSession(mondayChild);
        timetable.addNewTrainingSession(thursdayChild);
        timetable.addNewTrainingSession(saturdayChild);

        assertEquals(List.of(mondayChild), timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY));
        assertEquals(List.of(thursdayChild, thursdayAdult), timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY));
        assertEquals(List.of(), timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession session = new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        assertEquals(List.of(session), timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        assertEquals(List.of(), timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)));
    }
}
