import java.util.*;

public class Timetable {
    private final Map<DayOfWeek, NavigableMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new EnumMap<>(DayOfWeek.class);
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }
// Метод добавления тренировки
    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        NavigableMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(day);
        List<TrainingSession> sessions = daySessions.get(time);

        if (sessions == null) {
            sessions = new ArrayList<>();
            daySessions.put(time, sessions);
        }
            sessions.add(trainingSession);
    }
// метод получения списка тренировок за определенный день
    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        List<TrainingSession> result = new ArrayList<>();
        NavigableMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(dayOfWeek);

        for (TimeOfDay time : daySessions.navigableKeySet()) {
            result.addAll(daySessions.get(time));
        }

        return result;
    }
// метод получения списка тренировок в определенный день и время
    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        NavigableMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(dayOfWeek);
        List<TrainingSession> sessions = daySessions.get(timeOfDay);

        if (sessions != null) {
            return new ArrayList<>(sessions);
        } else {
            return Collections.emptyList();
        }
    }

    // Метод для подсчёта тренировок по тренерам
    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> coachCounts = new HashMap<>();

        // Перебираем все дни недели
        for (DayOfWeek day : timetable.keySet()) {
            NavigableMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(day);

            // Перебираем все тренировки в этот день
            for (List<TrainingSession> sessions : daySessions.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    coachCounts.put(coach, coachCounts.getOrDefault(coach, 0) + 1);
                }
            }
        }

        // Создаём список объектов CounterOfTrainings
        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachCounts.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        // Сортируем список по убыванию количества тренировок
        result.sort((a, b) -> Integer.compare(b.getCount(), a.getCount()));

        return result;
    }
}