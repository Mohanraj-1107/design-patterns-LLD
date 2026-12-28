package structural.decorator.com.example.java;

public class Main {
    public static void main(String[] args) {
        Coffee simpleCoffee=new SimpleCoffee();
        simpleCoffee=new MilkDecorator(simpleCoffee);
        simpleCoffee=new SugarDecorator(simpleCoffee);
        simpleCoffee=new ChocolateDecorator(simpleCoffee);
        simpleCoffee.cost(0);
        simpleCoffee.description();
    }
}
