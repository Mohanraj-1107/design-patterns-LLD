package creational.abstract_factory;

public class MacOSButton implements Button {

	@Override
	public Button createButton() {
		return new MacOSButton();
	}
}
