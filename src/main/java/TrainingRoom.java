import java.util.List;
import java.util.Scanner;

public class TrainingRoom {
    public static void main(String[] args) {
        Timetable timetable = new Timetable();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1. Добавить тренировку");
            System.out.println("2. Показать расписание на день");
            System.out.println("3. Найти тренировки по времени");
            System.out.println("4. Показать количество тренировок по тренерам");
            System.out.println("5. Выйти");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTrainingSession(timetable, scanner);
                    break;
                case 2:
                    showTimetableForDay(timetable, scanner);
                    break;
                case 3:
                    findTrainingSessionsByTime(timetable, scanner);
                    break;
                case 4:
                    showTrainingCountByCoaches(timetable);
                    break;
                case 5:
                    System.out.println("Выход.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Некорректный ввод. Попробуйте ввести необходимый пункт снова.");
            }
        }
    }

    private static void addTrainingSession(Timetable timetable, Scanner scanner) {
        System.out.println("\nДобавление новой тренировки");

        System.out.print("Введите название группы: ");
        String groupTitle = scanner.nextLine();

        System.out.print("Введите тип группы (CHILD или ADULT): ");
        Age groupAge = Age.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Введите длительность тренировки (в минутах): ");
        int duration = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера

        Group group = new Group(groupTitle, groupAge, duration);

        System.out.print("Введите фамилию тренера: ");
        String coachSurname = scanner.nextLine();

        System.out.print("Введите имя тренера: ");
        String coachName = scanner.nextLine();

        System.out.print("Введите отчество тренера: ");
        String coachMiddleName = scanner.nextLine();

        Coach coach = new Coach(coachSurname, coachName, coachMiddleName);

        System.out.print("Введите день недели (MONDAY, TUESDAY, ..., SUNDAY): ");
        String day = scanner.nextLine();
        DayOfWeek dayOfWeek = DayOfWeek.valueOf(day);

        System.out.print("Введите час начала тренировки (0-23): ");
        int hours = scanner.nextInt();

        System.out.print("Введите минуты начала тренировки (0-59): ");
        int minutes = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера

        TimeOfDay timeOfDay = new TimeOfDay(hours, minutes);

        TrainingSession trainingSession = new TrainingSession(group, coach, dayOfWeek, timeOfDay);
        timetable.addNewTrainingSession(trainingSession);

        System.out.println("Тренировка успешно добавлена!");
    }

    private static void showTimetableForDay(Timetable timetable, Scanner scanner) {
        System.out.print("\nВведите день недели (MONDAY, TUESDAY, ..., SUNDAY): ");
        String day = scanner.nextLine();
        DayOfWeek dayOfWeek = DayOfWeek.valueOf(day);

        List<TrainingSession> sessions = timetable.getTrainingSessionsForDay(dayOfWeek);

        if (sessions.isEmpty()) {
            System.out.println("На этот день тренировок нет.");
        } else {
            System.out.println("\nРасписание на " + dayOfWeek + ":");
            for (TrainingSession session : sessions) {

                String hours = session.getTimeOfDay().getHours() < 10 ? "0" + session.getTimeOfDay().getHours() : "" + session.getTimeOfDay().getHours();
                String minutes = session.getTimeOfDay().getMinutes() < 10 ? "0" + session.getTimeOfDay().getMinutes() : "" + session.getTimeOfDay().getMinutes();

                System.out.println(
                        hours + ":" +
                                minutes + " - " +
                                session.getGroup().getTitle() + " (" +
                                session.getGroup().getAge() + ",ФИО тренера: " +
                                session.getCoach().getSurname() + " " +
                                session.getCoach().getName().charAt(0) + " " +
                                session.getCoach().getMiddleName().charAt(0) + ")"
                );
            }
        }
    }

    private static void findTrainingSessionsByTime(Timetable timetable, Scanner scanner) {
        System.out.print("\nВведите день недели (MONDAY, TUESDAY, ..., SUNDAY): ");
        String day = scanner.nextLine();
        DayOfWeek dayOfWeek = DayOfWeek.valueOf(day);

        System.out.print("Введите час начала тренировки (0-23): ");
        int hours = scanner.nextInt();

        System.out.print("Введите минуты начала тренировки (0-59): ");
        int minutes = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера

        TimeOfDay timeOfDay = new TimeOfDay(hours, minutes);
        List<TrainingSession> sessions = timetable.getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay);

        if (sessions.isEmpty()) {
            System.out.println("На это время тренировок нет.");
        } else {
            System.out.println("\nТренировки на " + dayOfWeek + " в " + hours + ":" + minutes + ":");
            for (TrainingSession session : sessions) {
                System.out.println(
                        session.getGroup().getTitle() + " (" +
                                session.getGroup().getAge() + ",ФИО тренера: " +
                                session.getCoach().getSurname() + " " +
                                session.getCoach().getName().charAt(0) + " " +
                                session.getCoach().getMiddleName().charAt(0) + ")"
                );
            }
        }
    }

    private static void showTrainingCountByCoaches(Timetable timetable) {
        List<CounterOfTrainings> counts = timetable.getCountByCoaches();

        if (counts.isEmpty()) {
            System.out.println("\nНет данных о тренировках.");
        } else {
            System.out.println("\nКоличество тренировок по тренерам:");
            for (CounterOfTrainings counter : counts) {
                Coach coach = counter.getCoach();
                System.out.println(
                        coach.getSurname() + " " +
                                coach.getName().charAt(0) + "." +
                                coach.getMiddleName().charAt(0) + " - " +
                                counter.getCount() + " тренировок"
                );
            }
        }
    }
}