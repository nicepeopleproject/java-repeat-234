package ru.exedrive;

public abstract class Device {
    private boolean isOn;
    private String id;

    public Device(String id) {
        this.id = id;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }

    public String getId() {
        return id;
    }

    public abstract void on();

    public abstract void off();
}
