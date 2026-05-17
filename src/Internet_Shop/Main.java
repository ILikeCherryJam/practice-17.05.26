package Internet_Shop;

import java.util.Collections;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Order> orders = new ArrayList<>();

        orders.add(new Order("Alex", 5000, 3));
        orders.add(new Order("Bob", 10000, 2));
        orders.add(new Order("John", 10000, 7));

        Collections.sort(orders);

        System.out.println(orders);
    }
}