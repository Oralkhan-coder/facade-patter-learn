package facade;

import model.IDevice;
import model.impl.Light;
import model.impl.MusicSystem;
import model.impl.SecurityCamera;
import model.impl.Thermostat;

public class HomeAutomationFacade {
    private IDevice light;
    private IDevice musicSystem;
    private IDevice thermostat;
    private IDevice securityCamera;

    public HomeAutomationFacade(IDevice light, IDevice musicSystem, IDevice thermostat, IDevice securityCamera) {
        this.light = light;
        this.musicSystem = musicSystem;
        this.thermostat = thermostat;
        this.securityCamera = securityCamera;
    }

    public void activateNightMode() {
        System.out.println("\nActivating Night Mode");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        SecurityCamera c = getActualDevice(securityCamera, SecurityCamera.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && l.isOn()) {
            light.operate();
        }
        if (m != null && m.isPlaying()) {
            musicSystem.operate();
        }
        if (t != null) {
            t.setTemperature(18);
        }
        if (c != null && !c.isActive()) {
            securityCamera.operate();
        }
        System.out.println("Night Mode activated");
    }

    public void activatePartyMode() {
        System.out.println("\nActivating Party Mode");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && !l.isOn()) {
            light.operate();
        }
        if (m != null && !m.isPlaying()) {
            musicSystem.operate();
        }
        if (t != null) {
            t.setTemperature(24);
        }
        System.out.println("Party Mode ready");
    }

    public void activateLeaveHomeMode() {
        System.out.println("\nActivating Leave Home Mode");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        SecurityCamera c = getActualDevice(securityCamera, SecurityCamera.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && l.isOn()) {
            light.operate();
        }
        if (m != null && m.isPlaying()) {
            musicSystem.operate();
        }
        if (t != null) {
            t.setTemperature(16);
        }
        if (c != null && !c.isActive()) {
            securityCamera.operate();
        }
        System.out.println("Home secured");
    }

    public void activateArriveHomeMode() {
        System.out.println("\nActivating Arrive Home Mode");
        Light l = getActualDevice(light, Light.class);
        SecurityCamera c = getActualDevice(securityCamera, SecurityCamera.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && !l.isOn()) {
            light.operate();
        }
        if (t != null) {
            t.setTemperature(22);
        }
        if (c != null && c.isActive()) {
            securityCamera.operate();
        }
        System.out.println("Welcome home");
    }

    public void activateMovieMode() {
        System.out.println("\nActivating Movie Mode");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && l.isOn()) {
            light.operate();
        }
        if (m != null && !m.isPlaying()) {
            musicSystem.operate();
        }
        if (t != null) {
            t.setTemperature(21);
        }
        System.out.println("Movie Mode ready");
    }

    public void activateWorkMode() {
        System.out.println("\nActivating Work Mode");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        SecurityCamera c = getActualDevice(securityCamera, SecurityCamera.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        
        if (l != null && !l.isOn()) {
            light.operate();
        }
        if (m != null && m.isPlaying()) {
            musicSystem.operate();
        }
        if (t != null) {
            t.setTemperature(20);
        }
        if (c != null && c.isActive()) {
            securityCamera.operate();
        }
        System.out.println("Work Mode activated");
    }

    public void showStatus() {
        System.out.println("\nCurrent Status");
        Light l = getActualDevice(light, Light.class);
        MusicSystem m = getActualDevice(musicSystem, MusicSystem.class);
        Thermostat t = getActualDevice(thermostat, Thermostat.class);
        SecurityCamera c = getActualDevice(securityCamera, SecurityCamera.class);
        
        if (l != null) {
            System.out.println("Light: " + (l.isOn() ? "ON" : "OFF"));
        }
        if (m != null) {
            System.out.println("Music: " + (m.isPlaying() ? "PLAYING" : "OFF"));
        }
        if (t != null) {
            System.out.println("Temperature: " + t.getTemperature() + " C");
        }
        if (c != null) {
            System.out.println("Camera: " + (c.isActive() ? "ACTIVE" : "OFF"));
        }
    }

    private <T> T getActualDevice(IDevice device, Class<T> type) {
        IDevice current = device;
        while (current != null) {
            if (type.isInstance(current)) {
                return type.cast(current);
            }
            if (current instanceof decarator.DeviceDecorator) {
                current = ((decarator.DeviceDecorator) current).getDecoratedDevice();
            } else {
                break;
            }
        }
        return null;
    }
}
