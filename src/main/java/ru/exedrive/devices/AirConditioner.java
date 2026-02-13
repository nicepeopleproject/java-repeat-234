package ru.exedrive.devices;

import ru.exedrive.Device;

public class AirConditioner extends Device {
    private double temperature;
    private double minTemp;
    private double maxTemp;

    public AirConditioner(String id, double temperature, double minTemp, double maxTemp) {
        super(id);
        this.temperature = temperature;
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
    }

    public void on(){
        if (!super.isOn()){
            super.setOn(true);
            System.out.println("Кондиционер включен");
        }
    }

    public void off(){
        if (super.isOn()){
            super.setOn(false);;
            System.out.println("Кондиционер выключен");
        }
    }

    public void changeTemperature(double newTemperature){
        if (isOn() && newTemperature != temperature && newTemperature >= minTemp && newTemperature<= maxTemp){
            temperature = newTemperature;
            System.out.println("Температура изменена, текущая температура: " + temperature);

        }
    }
}
