package Students_rate;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Student s1 = new Student("Alex");
        s1.grades.addAll(Arrays.asList(90, 80, 85));

        Student s2 = new Student("Bob");
        s2.grades.addAll(Arrays.asList(60, 70, 65));

        Student s3 = new Student("John");
        s3.grades.addAll(Arrays.asList(100, 95, 98));

        students.add(s1);
        students.add(s2);
        students.add(s3);

        // Средний балл каждого
        for (Student s : students) {
            System.out.println(s.name + ": " + s.getAverage());
        }

        // Лучший студент
        Student best = students.get(0);

        for (Student s : students) {
            if (s.getAverage() > best.getAverage()) {
                best = s;
            }
        }

        System.out.println("\nЛучший студент: " + best.name);

        // Балл меньше 70
        System.out.println("\nСтуденты ниже 70:");

        for (Student s : students) {
            if (s.getAverage() < 70) {
                System.out.println(s.name);
            }
        }

        // Сортировка
        students.sort((a, b) ->
                Double.compare(b.getAverage(), a.getAverage()));

        System.out.println("\nПосле сортировки:");
        System.out.println(students);
    }
}