public class CommandDemo {
    public static void main(String[] args) {
        // create receiver
        LightReceiver light = new LightReceiver();

        // create command
        CommandAction command = new LightOnCommand(light);

        // create invoker
        RemoteControlInvoker remote = new RemoteControlInvoker();

        // setting command and execute
        remote.setCommand(command);
        remote.pressButton();
    }
}
