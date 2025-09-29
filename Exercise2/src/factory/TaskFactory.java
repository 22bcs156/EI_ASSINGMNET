package factory;
public class TaskFactory {
    public static Task createTask(String n,String s,String e){ return new Task(n,s,e); }
}
