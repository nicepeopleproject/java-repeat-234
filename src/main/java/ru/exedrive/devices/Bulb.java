package ru.exedrive.devices;

import ru.exedrive.Device;

public class Bulb extends Device {
    private boolean isOn;

    public Bulb(String id) {
        super(id);
    }

    public void on(){
        if (!super.isOn()){
            super.setOn(true);
            System.out.println("Лампочка включена");
        }

    }

    public void off(){
        if (super.isOn()){
            super.setOn(false);
            System.out.println("Лампочка выключена");
        }

    }
}
