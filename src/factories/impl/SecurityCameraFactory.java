package factories.impl;

import factories.ISmartHouseFactory;
import model.IDevice;
import model.impl.SecurityCamera;

public class SecurityCameraFactory implements ISmartHouseFactory {
    @Override
    public IDevice createSmartHouseItem() {
        return new SecurityCamera();
    }
}

