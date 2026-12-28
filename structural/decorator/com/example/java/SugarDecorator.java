package structural.decorator.com.example.java;

public class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public void cost(int cost){
        cost=cost+10;
        coffee.cost(cost);
    }

    @Override
    public void description(){
        coffee.description();
        System.out.println("Sugar added :");
    }
}
