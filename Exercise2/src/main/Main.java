package main;
import schedule.*;
import factory.*;
import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ScheduleManager mgr=ScheduleManager.getInstance();
        while(true){
            System.out.println("1.Add 2.Remove 3.View 0.Exit");
            String c=sc.nextLine();
            if(c.equals("0")) break;
            switch(c){
                case "1":
                    System.out.print("Task name: "); String n=sc.nextLine();
                    System.out.print("Start: "); String s=sc.nextLine();
                    System.out.print("End: "); String e=sc.nextLine();
                    mgr.addTask(TaskFactory.createTask(n,s,e)); break;
                case "2":
                    System.out.print("Name to remove: "); String r=sc.nextLine();
                    mgr.removeTask(r); break;
                case "3": mgr.viewTasks(); break;
            }
        }
    }
}
