package creational.abstract_factory;

public class WindowsButton implements Button{

	@Override
	public Button createButton() {
        return new WindowsButton();
	}
    
}
