package NetShop_Cart;

import java.util.ArrayList;

public class Main {

    static ArrayList<Product> cart = new ArrayList<>();

    static void addProduct(String name, int price, int quantity) {

        for (Product p : cart) {
            if (p.name.equalsIgnoreCase(name)) {
                p.quantity += quantity;
                return;
            }
        }

        cart.add(new Product(name, price, quantity));
    }

    static void removeProduct(String name) {
        cart.removeIf(p -> p.name.equalsIgnoreCase(name));
    }

    static int totalPrice() {
        int sum = 0;

        for (Product p : cart) {
            sum += p.price * p.quantity;
        }

        return sum;
    }

    static Product mostExpensive() {
        Product max = cart.get(0);

        for (Product p : cart) {
            if (p.price > max.price) {
                max = p;
            }
        }

        return max;
    }

    static Product findProduct(String name) {
        for (Product p : cart) {
            if (p.name.equalsIgnoreCase(name)) {
                return p;
            }
        }

        return null;
    }

    static void applyDiscount() {
        for (Product p : cart) {
            if (p.price > 10000) {
                p.price *= 0.85;
            }
        }
    }

    public static void main(String[] args) {

        addProduct("Phone", 120000, 1);
        addProduct("Mouse", 5000, 2);
        addProduct("Phone", 120000, 1);

        System.out.println(cart);

        System.out.println("Общая стоимость: " + totalPrice());

        System.out.println("Самый дорогой: " + mostExpensive());

        System.out.println("Поиск: " + findProduct("Mouse"));

        applyDiscount();

        System.out.println("После скидки:");
        System.out.println(cart);
    }
}