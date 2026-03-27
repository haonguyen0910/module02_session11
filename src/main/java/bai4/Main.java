package bai4;

public class Main {
    public static void main(String[] args) {

        Device[] devices = new Device[3];

        devices[0] = new SmartPhone(1, "iPhone");
        devices[1] = new Laptop(2, "Dell XPS");
        devices[2] = new Television(3, "Samsung TV");

        for (Device d : devices) {
            d.showInfo();

            d.turnOn();

            // nếu có wifi
            if (d instanceof Connectable) {
                Connectable c = (Connectable) d;
                c.connectWifi();
            }

            // nếu sạc được
            if (d instanceof Chargeable) {
                Chargeable c = (Chargeable) d;
                c.charge();
            }

            d.turnOff();

            System.out.println("----------------------");
        }
    }
}
