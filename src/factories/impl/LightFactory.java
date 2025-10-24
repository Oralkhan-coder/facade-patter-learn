package factories.impl;

import factories.ISmartHouseFactory;
import model.IDevice;
import model.impl.Light;

public class LightFactory implements ISmartHouseFactory {
    @Override
    public IDevice createSmartHouseItem() {
        return new Light();
    }
}

