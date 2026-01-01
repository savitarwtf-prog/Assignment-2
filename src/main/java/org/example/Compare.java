package org.example;
import org.example.entities.Player;
public class Compare {
    public static void compareTwo(Player p1, Player p2) {
        if (p1.getAge() > p2.getAge()) {
            System.out.println(p1.getName() + " is older than " + p2.getName());
        } else if (p2.getAge() > p1.getAge()) {
            System.out.println(p2.getName() + " is older than " + p1.getName());
        } else {
            System.out.println("They are the same age");
        }
    }
}

