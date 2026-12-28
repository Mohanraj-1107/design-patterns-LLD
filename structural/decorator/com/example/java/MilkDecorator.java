package structural.decorator.com.example.java;

public class MilkDecorator extends CoffeeDecorator{

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public void cost(int cost){
        cost=cost+20;
        coffee.cost(cost);
    }

    @Override
    public void description(){
        coffee.description();
        System.out.println("Milk added :");
    }
}

