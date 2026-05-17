package Students_rate;

import java.util.*;

class Student {
    String name;
    ArrayList<Integer> grades = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    double getAverage() {
        if (grades.isEmpty()) return 0;

        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    @Override
    public String toString() {
        return name + " -> " + getAverage();
    }
}

