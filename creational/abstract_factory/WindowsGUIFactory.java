package creational.abstract_factory;

public class WindowsGUIFactory implements GUIFactory{

	@Override
	public Button createButton() {
		return new WindowsButton();
	}

	@Override
	public Checkbox creatCheckBox() {
		return new WindowsCheckBox();
	}
}
