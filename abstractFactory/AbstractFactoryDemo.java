public class AbstractFactoryDemo {
    public static void main(String[] args) {
        UIFactory windowsUIFactory = new WindowsUIFactory();
        ButtonUI windowsUIFactoryButton = windowsUIFactory.createButton();
        windowsUIFactoryButton.render();

        UIFactory macUIFactory = new MacUIFactory();
        CheckboxUI macUIFactoryCheckbox = macUIFactory.createCheckbox();
        macUIFactoryCheckbox.check();
    }
}
