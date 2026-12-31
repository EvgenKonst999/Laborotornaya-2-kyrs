import java.util.HashMap;
import java.util.Objects;

class Student {
    private final String name;
    private final String surname;
    private final int age;
    private final double averageGrade;

    public Student(String name, String surname, int age,
                   double averageGrade) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.averageGrade = averageGrade;
    }

    @Override
    public String toString() {
        return name + " " + surname + ", возраст: " + age +
                ", средний балл: " + averageGrade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student other = (Student) obj;

        return age == other.age &&
                Double.compare(averageGrade, other.averageGrade) == 0 &&
                Objects.equals(name, other.name) &&
                Objects.equals(surname, other.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age, averageGrade);
    }
}

public class StudentRegistry {

    private final HashMap<String, Student> students = new HashMap<>();

    // Добавление студента
    public void addStudent(String id, Student student) {
        students.put(id, student);
    }

    // Поиск студента
    public Student findStudent(String id) {
        return students.get(id);
    }

    // Удаление студента
    public void removeStudent(String id) {
        students.remove(id);
    }

    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();

        Student first = new Student("Иван", "Иванов", 19, 4.7);
        Student second = new Student("Анна", "Петрова", 20, 4.9);

        registry.addStudent("001", first);
        registry.addStudent("002", second);

        System.out.println("Студент 001: " + registry.findStudent("001"));
        System.out.println("Студент 002: " + registry.findStudent("002"));

        Student copy = new Student("Иван", "Иванов", 19, 4.7);

        System.out.println("Объекты равны: " + first.equals(copy));

        System.out.println("Хэш-коды совпадают: " +
                (first.hashCode() == copy.hashCode()));

        registry.removeStudent("001");

        if (registry.findStudent("001") == null) {
            System.out.println("Студент 001 удален.");
        }

        System.out.println("Студент 002: " + registry.findStudent("002"));
    }
}
