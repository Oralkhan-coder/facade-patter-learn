import decarator.impl.EnergySavingDecorator;
import decarator.impl.RemoteAccessDecorator;
import decarator.impl.VoiceControlDecorator;
import facade.HomeAutomationFacade;
import factories.ISmartHouseFactory;
import factories.impl.LightFactory;
import factories.impl.MusicSystemFactory;
import factories.impl.SecurityCameraFactory;
import factories.impl.ThermostatFactory;
import model.IDevice;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        ISmartHouseFactory lightFactory = new LightFactory();
        ISmartHouseFactory musicFactory = new MusicSystemFactory();
        ISmartHouseFactory thermostatFactory = new ThermostatFactory();
        ISmartHouseFactory cameraFactory = new SecurityCameraFactory();
        
        IDevice light = lightFactory.createSmartHouseItem();
        IDevice music = musicFactory.createSmartHouseItem();
        IDevice thermostat = thermostatFactory.createSmartHouseItem();
        IDevice camera = cameraFactory.createSmartHouseItem();
        
        light = new VoiceControlDecorator(new EnergySavingDecorator(light));
        music = new RemoteAccessDecorator(new EnergySavingDecorator(music));
        thermostat = new EnergySavingDecorator(thermostat);
        camera = new RemoteAccessDecorator(camera);
        
        HomeAutomationFacade home = new HomeAutomationFacade(light, music, thermostat, camera);
        
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("\nSmart Home Control System");
            System.out.println("1) Night Mode");
            System.out.println("2) Party Mode");
            System.out.println("3) Leave Home Mode");
            System.out.println("4) Arrive Home Mode");
            System.out.println("5) Movie Mode");
            System.out.println("6) Work Mode");
            System.out.println("7) Show Status");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    home.activateNightMode();
                    break;
                case 2:
                    home.activatePartyMode();
                    break;
                case 3:
                    home.activateLeaveHomeMode();
                    break;
                case 4:
                    home.activateArriveHomeMode();
                    break;
                case 5:
                    home.activateMovieMode();
                    break;
                case 6:
                    home.activateWorkMode();
                    break;
                case 7:
                    home.showStatus();
                    break;
                case 0:
                    System.out.println("\nExiting");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid option");
            }
        }
        
        scanner.close();
    }
}
