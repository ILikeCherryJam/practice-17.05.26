package Temperature_Analysis;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> temperatures =
                new ArrayList<>(Arrays.asList(
                        20, 27, 29, 31, 30,
                        18, 15, 28, 29, 30,
                        10, 22, 35, 36, 37
                ));

        // Самая длинная серия > 25
        int current = 0;
        int max = 0;

        for (int temp : temperatures) {

            if (temp > 25) {
                current++;
                max = Math.max(max, current);
            } else {
                current = 0;
            }
        }

        System.out.println("Макс серия >25: " + max);

        // Резкие скачки
        int jumps = 0;

        for (int i = 1; i < temperatures.size(); i++) {

            if (Math.abs(
                    temperatures.get(i) - temperatures.get(i - 1)
            ) > 10) {
                jumps++;
            }
        }

        System.out.println("Резких скачков: " + jumps);

        // Температуры выше среднего
        double avg = 0;

        for (int t : temperatures) {
            avg += t;
        }

        avg /= temperatures.size();

        System.out.println("Средняя: " + avg);

        System.out.println("Дни выше среднего:");

        for (int i = 0; i < temperatures.size(); i++) {

            if (temperatures.get(i) > avg) {
                System.out.println(
                        "День " + (i + 1) +
                                ": " + temperatures.get(i)
                );
            }
        }
    }
}