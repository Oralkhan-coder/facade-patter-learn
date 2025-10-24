package decarator.impl;

import decarator.DeviceDecorator;
import model.IDevice;

public class RemoteAccessDecorator extends DeviceDecorator {

    public RemoteAccessDecorator(IDevice decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void operate() {
        System.out.println("Remote access enabled for " + getName() + ".");
        super.operate();
    }
}