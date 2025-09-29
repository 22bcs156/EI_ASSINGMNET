package main;

import observer.*;
import command.*;
import singleton.*;
import factory.*;
import adapter.*;

public class Main {
    public static void main(String[] args){
        System.out.println("-- Observer --");
        NewsAgency ag = new NewsAgency();
        ag.addSubscriber(new PersonSubscriber("Alice"));
        ag.addSubscriber(new PersonSubscriber("Bob"));
        ag.publishNews("Stock market rises");

        System.out.println("-- Command --");
        Light lamp = new Light();
        new LightOnCommand(lamp).execute();
        new LightOffCommand(lamp).execute();

        System.out.println("-- Singleton --");
        AppConfig cfg = AppConfig.getInstance();
        System.out.println("Mode: "+cfg.getMode());

        System.out.println("-- Factory --");
        Task t = TaskFactory.createTask("Training","10:00","11:00");
        System.out.println(t);

        System.out.println("-- Adapter --");
        PaymentProcessor proc = new PaymentAdapter(new OldPaymentSystem());
        proc.pay("ACC123",500);
    }
}
