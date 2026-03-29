public class DeviceManagement {
    public static void main(String[] args) {
        Device[] inventory = {
                new SmartPhone(1, "iPhone 15 Pro"),
                new Laptop(2, "MacBook M3"),
                new Television(3, "Sony Bravia 4K")
        };

        for (Device d : inventory) {
            d.showBasicInfo();
            d.turnOn();

            // Kiểm tra khả năng kết nối Wifi
            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }

            // Kiểm tra khả năng sạc pin
            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }

            d.turnOff();
            System.out.println("------------------------------------");
        }
    }
}