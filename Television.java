class Television extends Device implements Connectable {
    public Television(int id, String name) { super(id, name); }

    @Override void turnOn() { System.out.println(name + " đang hiển thị logo hãng..."); }
    @Override void turnOff() { System.out.println(name + " đã vào chế độ chờ (Standby)..."); }

    @Override public void connectWifi() { System.out.println("-> Smart TV đang kết nối Internet để xem Youtube..."); }
}