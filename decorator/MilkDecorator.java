public class MilkDecorator extends CoffeeDecoratorBase {
    public MilkDecorator(CoffeeBase coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }

    public double cost() {
        return coffee.cost() + 20;
    }
}
