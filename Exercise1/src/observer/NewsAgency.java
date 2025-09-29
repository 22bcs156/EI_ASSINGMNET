package observer;
import java.util.*;

public class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber s) { subscribers.add(s); }
    public void removeSubscriber(Subscriber s) { subscribers.remove(s); }
    public void publishNews(String news) {
        for (Subscriber s : subscribers) s.update(news);
    }
}
