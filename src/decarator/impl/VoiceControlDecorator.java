package decarator.impl;

import decarator.DeviceDecorator;
import model.IDevice;

public class VoiceControlDecorator extends DeviceDecorator {

    public VoiceControlDecorator(IDevice decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void operate() {
        System.out.println("Voice control activated for " + getName() + ".");
        super.operate();
    }
}
