package Bank_Queue;


class Client {
    String name;
    boolean vip;

    Client(String name, boolean vip) {
        this.name = name;
        this.vip = vip;
    }

    @Override
    public String toString() {
        return name + (vip ? " VIP" : "");
    }
}