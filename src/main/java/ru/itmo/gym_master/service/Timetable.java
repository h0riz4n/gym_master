package ru.itmo.gym_master.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import ru.itmo.gym_master.model.Coach;
import ru.itmo.gym_master.model.TimeOfDay;
import ru.itmo.gym_master.model.TrainingSession;
import ru.itmo.gym_master.model.enums.DayOfWeek;

public class Timetable {

    private final Map<DayOfWeek, Map<TimeKey, List<TrainingSession>>> timetable = new LinkedHashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        TimeKey time = TimeKey.from(trainingSession.getTimeOfDay());
        timetable.computeIfAbsent(trainingSession.getDayOfWeek(), day -> new TreeMap<>())
            .computeIfAbsent(time, ignored -> new ArrayList<>())
            .add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        Map<TimeKey, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);
        if (sessionsByTime == null) {
            return new ArrayList<>();
        }
        List<TrainingSession> sessions = new ArrayList<>();
        sessionsByTime.values().forEach(sessions::addAll);
        return sessions;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeKey, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);
        if (sessionsByTime == null) {
            return new ArrayList<>();
        }
        List<TrainingSession> sessions = sessionsByTime.get(TimeKey.from(timeOfDay));
        return sessions == null ? new ArrayList<>() : new ArrayList<>(sessions);
    }

    public Map<String, Integer> getCountByCoaches() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Map<TimeKey, List<TrainingSession>> sessionsByTime : timetable.values()) {
            for (List<TrainingSession> sessions : sessionsByTime.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    String fullName = coach.getSurname() + " " + coach.getName() + " " + coach.getMiddleName();
                    counts.merge(fullName, 1, Integer::sum);
                }
            }
        }
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(counts.entrySet());
        sorted.sort(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()));
        Map<String, Integer> result = new LinkedHashMap<>();
        sorted.forEach(entry -> result.put(entry.getKey(), entry.getValue()));
        return result;
    }

    private record TimeKey(int hours, int minutes) implements Comparable<TimeKey> {
        private static TimeKey from(TimeOfDay time) {
            return new TimeKey(time.getHours(), time.getMinutes());
        }

        @Override
        public int compareTo(TimeKey other) {
            int hourComparison = Integer.compare(hours, other.hours);
            return hourComparison != 0 ? hourComparison : Integer.compare(minutes, other.minutes);
        }
    }
}
