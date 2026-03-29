class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) { super(id, name); }

    @Override void turnOn() { System.out.println(name + " đang khởi động hệ điều hành..."); }
    @Override void turnOff() { System.out.println(name + " đang tắt nguồn..."); }

    @Override public void connectWifi() { System.out.println("-> Đang kết nối Wifi cho điện thoại..."); }
    @Override public void charge() { System.out.println("-> Đang sạc pin điện thoại (Cổng Type-C)..."); }
}

class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) { super(id, name); }

    @Override void turnOn() { System.out.println(name + " đang mở màn hình..."); }
    @Override void turnOff() { System.out.println(name + " đang Shutting down..."); }

    @Override public void connectWifi() { System.out.println("-> Đang tìm kiếm mạng Wifi băng tần 5GHz..."); }
    @Override public void charge() { System.out.println("-> Đang sạc pin Laptop (Power Delivery)..."); }
}