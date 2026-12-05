package creational.abstract_factory;

public class WindowsCheckBox implements Checkbox {
    
    @Override 
    public Checkbox createCheckBox(){
        return new WindowsCheckBox();
    }
}
