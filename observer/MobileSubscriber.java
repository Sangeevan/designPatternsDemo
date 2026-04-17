public class MobileSubscriber implements NewsSubscriber {
    public void update(String news) {
        System.out.println("Mobile received: " + news);
    }
}
