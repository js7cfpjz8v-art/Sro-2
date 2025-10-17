import java.util.ArrayList;
import java.util.List;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Возраст студента должен быть не меньше 18 лет!");
        }
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

class School {
    private List<Student> students = new ArrayList<>();

    public void addStudent(String name, int age) {
        try {
            Student student = new Student(name, age);
            students.add(student);
            System.out.println("✅ Студент " + name + " успешно добавлен!");
        } catch (InvalidAgeException e) {
            System.out.println("⚠ Ошибка: " + e.getMessage());
        }
    }

    public void showStudents() {
        if (students.isEmpty()) {
            System.out.println("Список студентов пуст.");
        } else {
            System.out.println("Список студентов:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        School school = new School();

        school.addStudent("Иван", 17);
        school.addStudent("Мария", 19);
        school.addStudent("Антон", 22);

        school.showStudents();
    }
}