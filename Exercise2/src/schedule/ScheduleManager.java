package schedule;
import factory.Task;
import java.util.*;

public class ScheduleManager {
    private static ScheduleManager instance=null;
    private List<Task> tasks=new ArrayList<>();
    private ScheduleManager(){}
    public static ScheduleManager getInstance(){
        if(instance==null) instance=new ScheduleManager();
        return instance;
    }
    public void addTask(Task t){ tasks.add(t); System.out.println("Added: "+t); }
    public void removeTask(String name){
        tasks.removeIf(x->x.toString().contains(name));
        System.out.println("Removed tasks with name: "+name);
    }
    public void viewTasks(){
        if(tasks.isEmpty()) System.out.println("No tasks.");
        else tasks.forEach(System.out::println);
    }
}
