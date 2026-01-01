package org.example;

import org.example.entities.*;

public class Main {
    public static void main(String[] args) {

        Sport boxing = new Sport("Boxing", 1);
        Sport judo = new Sport("Judo", 1);

        Player p1 = new Player("Aldiyar", 18, "Boxer");
        Player p2 = new Player("Erasyl", 17, "Judoka");

        SportsClub club1 = new SportsClub("JetisyBox", boxing, p1);
        SportsClub club2 = new SportsClub("JetisyJudo", judo, p2);

        club1.display();
        System.out.println();
        club2.display();

        System.out.println("\nComparison:");
        Compare.compareTwo(p1, p2);
    }
}

