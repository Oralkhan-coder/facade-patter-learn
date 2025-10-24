package decarator.impl;


import decarator.DeviceDecorator;
import model.IDevice;

public class EnergySavingDecorator extends DeviceDecorator {

    public EnergySavingDecorator(IDevice decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void operate() {
        System.out.println("Optimizing energy usage for " + getName() + ".");
        super.operate();
    }
}