public class WindowsUIFactory implements UIFactory {
    public ButtonUI createButton() {
        return new WindowsButtonUI();
    }
    public CheckboxUI createCheckbox() {
        return new WindowsCheckboxUI();
    }
}
