package observer;
public class PersonSubscriber implements Subscriber {
    private String name;
    public PersonSubscriber(String name) { this.name = name; }
    public void update(String news) { System.out.println(name + " received: " + news); }
}
