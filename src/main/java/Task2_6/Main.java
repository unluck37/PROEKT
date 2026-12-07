package Task2_6;

import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Set<Student> students = new LinkedHashSet<>();
        students.add(new Student("Иван", "101", 1,
                Arrays.asList(5, 4, 5)));
        students.add(new Student("Анна", "101", 1,
                Arrays.asList(4, 3, 5)));
        students.add(new Student("Петр", "102", 1,
                Arrays.asList(2, 2, 3)));
        students.add(new Student("Мария", "201", 2,
                Arrays.asList(5, 5, 4)));
        removeStudents(students);
        transferStudents(students);
        printStudents(students, 2);
        printStudents(students, 3);
    }

    public static void removeStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void transferStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");

        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}