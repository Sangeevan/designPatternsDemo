public class MacUIFactory implements UIFactory {
    public ButtonUI createButton() {
        return new MacButtonUI();
    }
    public CheckboxUI createCheckbox() {
        return new MacCheckboxUI();
    }
}
