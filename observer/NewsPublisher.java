import java.util.ArrayList;
import java.util.List;

public class NewsPublisher {
    private List<NewsSubscriber> subscribers = new ArrayList<>();

    public void addSubscriber(NewsSubscriber sub) {
        subscribers.add(sub);
    }

    public void notifySubscribers(String news) {
        for (NewsSubscriber sub : subscribers) {
            sub.update(news);
        }
    }
}
