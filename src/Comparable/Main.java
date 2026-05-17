package Comparable;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        ArrayList<Player> players = new ArrayList<>();

        players.add(new Player("Alex", 50, 400));
        players.add(new Player("Bob", 70, 300));
        players.add(new Player("John", 70, 500));

        Collections.sort(players);

        System.out.println(players);
    }
}