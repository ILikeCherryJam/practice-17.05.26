package Internet_Shop;


class Order implements Comparable<Order> {

    String client;
    int totalPrice;
    int productsCount;

    Order(String client, int totalPrice, int productsCount) {
        this.client = client;
        this.totalPrice = totalPrice;
        this.productsCount = productsCount;
    }

    @Override
    public int compareTo(Order other) {

        if (this.totalPrice != other.totalPrice) {
            return other.totalPrice - this.totalPrice;
        }

        return other.productsCount - this.productsCount;
    }

    @Override
    public String toString() {
        return client + " " + totalPrice;
    }
}
