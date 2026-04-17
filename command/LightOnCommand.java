public class LightOnCommand implements CommandAction {
    private LightReceiver light;

    public LightOnCommand(LightReceiver light) {
        this.light = light;
    }

    public void execute() {
        light.turnOn();
    }
}
