package LinkedList;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        LinkedList<String> playlist = new LinkedList<>();

        playlist.add("Song 1");
        playlist.add("Song 2");
        playlist.add("Song 3");
        playlist.add("Song 4");

        ListIterator<String> iterator =
                playlist.listIterator();

        String current = iterator.next();

        System.out.println("Текущая: " + current);

        // Следующая
        if (iterator.hasNext()) {
            current = iterator.next();
            System.out.println("Следующая: " + current);
        }

        // Предыдущая
        if (iterator.hasPrevious()) {
            current = iterator.previous();
            System.out.println("Предыдущая: " + current);
        }

        // Повтор
        System.out.println("Повтор: " + current);

        // Удаление
        playlist.remove("Song 2");

        // Перемешивание
        Collections.shuffle(playlist);

        System.out.println("Playlist:");
        System.out.println(playlist);
    }
}