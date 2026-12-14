public final class Course {
    private final String code;
    private final String title;
    private final String teacher;
    private final int credits;
    private final int students;

    public Course(String code, String title, String teacher, int credits, int students) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Укажите код курса");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Укажите название курса");
        }
        if (teacher == null || teacher.isBlank()) {
            throw new IllegalArgumentException("Укажите преподавателя");
        }
        if (credits < 1 || credits > 10) {
            throw new IllegalArgumentException("Число кредитов должно быть от 1 до 10");
        }
        if (students < 0) {
            throw new IllegalArgumentException("Число студентов не может быть отрицательным");
        }

        this.code = code;
        this.title = title;
        this.teacher = teacher;
        this.credits = credits;
        this.students = students;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTeacher() {
        return teacher;
    }

    public int getCredits() {
        return credits;
    }

    public int getStudents() {
        return students;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Course other && code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return code + " — " + title;
    }
}
