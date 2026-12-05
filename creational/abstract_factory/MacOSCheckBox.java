package creational.abstract_factory;

public class MacOSCheckBox implements Checkbox {

	@Override
	public Checkbox createCheckBox() {
		return new MacOSCheckBox();
	}
}
