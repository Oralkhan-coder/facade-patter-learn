package decarator;

import model.IDevice;

public abstract class DeviceDecorator implements IDevice {
    protected IDevice decoratedDevice;

    public DeviceDecorator(IDevice decoratedDevice) {
        this.decoratedDevice = decoratedDevice;
    }

    @Override
    public void operate() {
        decoratedDevice.operate();
    }

    @Override
    public String getName() {
        return decoratedDevice.getName();
    }

    public IDevice getDecoratedDevice() {
        return decoratedDevice;
    }
}
