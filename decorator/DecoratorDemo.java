public class DecoratorDemo {
    public static void main(String[] args) {
        CoffeeBase coffee = new MilkDecorator(new SimpleCoffee());
        System.out.println(coffee.getDescription());
        System.out.println(coffee.cost());
    }
}
