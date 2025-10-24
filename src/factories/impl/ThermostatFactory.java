package factories.impl;

import factories.ISmartHouseFactory;
import model.IDevice;
import model.impl.Thermostat;

public class ThermostatFactory implements ISmartHouseFactory {
    @Override
    public IDevice createSmartHouseItem() {
        return new Thermostat();
    }
}

