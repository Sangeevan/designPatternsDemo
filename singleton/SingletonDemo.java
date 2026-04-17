public class SingletonDemo {
    public static void main(String[] args) {
        AppConfigSingleton obj1 = AppConfigSingleton.getInstance();
        AppConfigSingleton obj2 = AppConfigSingleton.getInstance();

        obj1.showConfig();
        obj2.showConfig();
        System.out.println(obj1 == obj2); // true
    }
}
