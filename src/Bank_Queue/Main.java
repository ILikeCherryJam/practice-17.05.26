package Bank_Queue;

import java.util.LinkedList;

public class Main {

    static LinkedList<Client> queue = new LinkedList<>();

    static void addClient(Client client) {

        if (client.vip) {
            queue.addFirst(client);
        } else {
            queue.addLast(client);
        }
    }

    static void serveClient() {

        if (!queue.isEmpty()) {
            System.out.println(
                    "Обслужен: " + queue.removeFirst()
            );
        }
    }

    // Если клиент дальше 10 позиции
    static void moveCloser() {

        if (queue.size() > 10) {

            Client client = queue.remove(10);
            queue.add(3, client);
        }
    }

    public static void main(String[] args) {

        addClient(new Client("Alex", false));
        addClient(new Client("Bob", false));
        addClient(new Client("John", true));

        System.out.println(queue);

        serveClient();

        System.out.println(queue);
    }
}