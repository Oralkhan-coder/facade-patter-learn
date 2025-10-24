package model.impl;

import model.IDevice;

public class Thermostat implements IDevice {
    private int temperature = 22;
    private boolean isOn = true;

    @Override
    public void operate() {
        System.out.println("Thermostat set to " + temperature + "°C.");
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Temperature adjusted to " + temperature + "°C.");
    }

    public int getTemperature() {
        return temperature;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }

    @Override
    public String getName() {
        return "Thermostat";
    }
}
