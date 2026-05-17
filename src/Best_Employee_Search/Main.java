package Best_Employee_Search;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Alex", 3000, 2));
        employees.add(new Employee("Bob", 7000, 8));
        employees.add(new Employee("John", 10000, 5));
        employees.add(new Employee("Mike", 9000, 10));

        Comparator<Employee> bySalary =
                (a, b) -> b.salary - a.salary;

        Comparator<Employee> byExperience =
                (a, b) -> b.experience - a.experience;

        Comparator<Employee> byName =
                (a, b) -> a.name.compareTo(b.name);

        // Самый опытный
        Employee mostExperienced =
                Collections.max(employees, byExperience);

        System.out.println(
                "Самый опытный: " + mostExperienced
        );

        // Самый дорогой
        Employee mostExpensive =
                Collections.max(employees, bySalary);

        System.out.println(
                "Самый дорогой: " + mostExpensive
        );

        // Топ 3
        employees.sort(bySalary);

        System.out.println("Топ 3:");

        for (int i = 0; i < 3; i++) {
            System.out.println(employees.get(i));
        }
    }
}