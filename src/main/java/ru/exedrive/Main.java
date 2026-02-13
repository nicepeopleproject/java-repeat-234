package ru.exedrive;

import ru.exedrive.devices.AirConditioner;import ru.exedrive.devices.Bulb;import ru.exedrive.devices.Socket;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Device bulb1 = new Bulb("Лампочка 1");
        Device bulb2 = new Bulb("Лампочка 2");
        Device bulb3 = new Bulb("Лампочка 3");
        bulb1.on();
        bulb2.on();



        Device socket1 = new Socket("Розетка 1");
        Device socket2 = new Socket("Розетка 2");
        socket1.on();
        Device airConditioner1 = new AirConditioner("Кондиционер 1", 20, 5, 40);
        airConditioner1.on();

        SmartHome smartHome = new SmartHome();
        smartHome.register(bulb1);
        smartHome.register(bulb2);
        smartHome.register(bulb3);

        smartHome.register(socket1);
        smartHome.register(socket2);

        smartHome.register(airConditioner1);

        smartHome.disableAllDevices();


    }
}