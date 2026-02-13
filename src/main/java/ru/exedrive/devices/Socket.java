package ru.exedrive.devices;

import ru.exedrive.Device;

public class Socket extends Device {

    public Socket(String id) {
        super(id);
    }

    public void on(){
        if (!super.isOn()){
            super.setOn(true);
            System.out.println("Розетка включена");
        }

    }

    public void off(){
        if (super.isOn()){
            super.setOn(false);;
            System.out.println("Розетка выключена");
        }

    }
}
