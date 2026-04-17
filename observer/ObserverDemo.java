public class ObserverDemo {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();
        publisher.addSubscriber(new MobileSubscriber());

        publisher.notifySubscribers("Breaking News!");
    }
}
