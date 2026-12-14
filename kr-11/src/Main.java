import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        catalog.add(new Course("J01", "Основы Java", "Орлова", 4, 28));
        catalog.add(new Course("DB1", "Базы данных", "Петров", 5, 34));
        catalog.add(new Course("A01", "Алгоритмы", "Орлова", 5, 42));
        catalog.add(new Course("W01", "Веб-разработка", "Петров", 4, 20));
        catalog.add(new Course("T01", "Тестирование", "Орлова", 3, 12));

        List<Course> all = catalog.getAll();
        System.out.println("Все курсы");
        for (Course course : all) {
            System.out.println(course + ", " + course.getTeacher()
                    + ", кредитов " + course.getCredits()
                    + ", студентов " + course.getStudents());
        }

        System.out.println("Поиск DB1: " + catalog.findByCode("DB1")
                .map(Course::getTitle).orElse("курс не найден"));
        System.out.println("Курсы Орловой по числу студентов: "
                + catalog.titlesByTeacher("Орлова"));

        System.out.println("Группировка по кредитам");
        catalog.groupByCredits().forEach((credits, courses) ->
                System.out.println(credits + " -> " + courses));

        // Очищаем полученный список и проверяем, что каталог сохранился.
        all.clear();
        System.out.println("После очистки копии в каталоге курсов: " + catalog.getAll().size());

        try {
            Course invalid = new Course("ML1", "Машинное обучение", "Петров", 11, 15);
            catalog.add(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании курса: " + e.getMessage());
        }

        try {
            catalog.add(new Course("J01", "Продвинутая Java", "Орлова", 5, 18));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении курса: " + e.getMessage());
        }

        System.out.println("Удаление DB1: " + catalog.remove("DB1"));
        System.out.println("Повторное удаление DB1: " + catalog.remove("DB1"));
        System.out.println("Поиск DB1 после удаления: " + catalog.findByCode("DB1")
                .map(Course::getTitle).orElse("курс не найден"));
    }
}
