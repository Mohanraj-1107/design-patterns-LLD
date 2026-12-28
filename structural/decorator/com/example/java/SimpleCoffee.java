package structural.decorator.com.example.java;

// concrete component
public class SimpleCoffee implements Coffee{

    @Override
    public void cost(int cost) {
        System.out.println("Cost is : "+cost);
    }

    @Override
    public void description() {
        System.out.println("Simple coffee : ");
    }
}
