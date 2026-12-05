package creational.abstract_factory;

public class Client {
    
    private GUIFactory factory;
    private Button button;
    private Checkbox checkbox;

    public Client(GUIFactory factory){
        this.factory=factory;
        this.button=factory.createButton();
        this.checkbox=factory.creatCheckBox();
    }

    public void getTypes(){
        System.out.println(checkbox.getClass());
        System.out.println(button.getClass());
        System.out.println(factory.getClass());
    }
}