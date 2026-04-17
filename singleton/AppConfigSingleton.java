public class AppConfigSingleton {
    private static AppConfigSingleton instance;

    private AppConfigSingleton() {
        System.out.println("Singleton Instance Created");
    }

    public static AppConfigSingleton getInstance() {
        if (instance == null) {
            instance = new AppConfigSingleton();
        }
        return instance;
    }

    public void showConfig() {
        System.out.println("Configuration Loaded");
    }
}
