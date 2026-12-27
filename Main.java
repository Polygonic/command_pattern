public class Main {
    public static void main(String[] args) {
        CentralHub hub = new CentralHub();

        Light light = new Light();
        Thermostat thermostat = new Thermostat();
        MusicPlayer musicPlayer = new MusicPlayer();

        hub.setCommand(new LightOnCommand(light));
        hub.pressButton();

        hub.setCommand(new IncreaseTemperatureCommand(thermostat));
        hub.pressButton();

        hub.setCommand(new MusicOnCommand(musicPlayer));
        hub.pressButton();

        hub.setCommand(new DecreaseVolumeCommand(musicPlayer));
        hub.pressButton();

        hub.setCommand(new LightOffCommand(light));
        hub.pressButton();
    }
}
