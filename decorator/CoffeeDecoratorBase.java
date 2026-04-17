public abstract class CoffeeDecoratorBase implements CoffeeBase {
    protected CoffeeBase coffee;
    public CoffeeDecoratorBase(CoffeeBase coffee) {
        this.coffee = coffee;
    }
}
