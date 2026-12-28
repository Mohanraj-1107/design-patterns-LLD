package structural.decorator.com.example.java;

public class ChocolateDecorator extends CoffeeDecorator {

    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public void cost(int cost){
        cost=cost+30;
        coffee.cost(cost);
    }

    @Override
    public void description(){
        coffee.description();
        System.out.println("Chocolate added :");
    }
}
