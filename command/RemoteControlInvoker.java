public class RemoteControlInvoker {
    private CommandAction command;

    public void setCommand(CommandAction command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}
