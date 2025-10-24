package factories.impl;

import factories.ISmartHouseFactory;
import model.IDevice;
import model.impl.MusicSystem;

public class MusicSystemFactory implements ISmartHouseFactory {
    @Override
    public IDevice createSmartHouseItem() {
        return new MusicSystem();
    }
}

