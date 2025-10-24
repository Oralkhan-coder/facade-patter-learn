package model.impl;

import model.IDevice;

public class Light implements IDevice {
    private boolean isOn = false;

    @Override
    public void operate() {
        isOn = !isOn;
        System.out.println("Light is turning " + (isOn ? "ON" : "OFF") + ".");
    }

    @Override
    public String getName() {
        return "Light";
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }
}