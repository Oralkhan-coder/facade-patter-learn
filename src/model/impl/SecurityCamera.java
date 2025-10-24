package model.impl;

import model.IDevice;

public class SecurityCamera implements IDevice {
    private boolean active = false;

    @Override
    public void operate() {
        active = !active;
        System.out.println("Security Camera " + (active ? "activated" : "deactivated") + ".");
    }

    @Override
    public String getName() {
        return "Security Camera";
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}