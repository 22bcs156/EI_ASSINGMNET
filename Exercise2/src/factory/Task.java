package factory;
public class Task {
    private String name, start, end;
    public Task(String n,String s,String e){ name=n; start=s; end=e; }
    public String toString(){ return name+" ("+start+"-"+end+")"; }
}
