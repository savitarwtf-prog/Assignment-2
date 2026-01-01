package org.example.entities;

public class Compare {

    public static void Compare(Player player1,Player player2){
        if(player1.getAge()>player2.getAge()){
                System.out.println(player1.getName() + " is older than " + player2.getName());
        }else if(player2.getAge()>player1.getAge()){
            System.out.println(player2.getName() + " is older than " + player1.getName());
        }else{
            System.out.println(" player1 and player2 are the same age. " );
        }
    }
    public static void CompareThreePlayers(Player player1,Player player2,Player player3) {
        if (player1.getAge() > player3.getAge()) {
            System.out.println(player1.getName() + " is older than " + player3.getName());
        } else if (player3.getAge() > player1.getAge()) {
            System.out.println(player3.getName() + " is older than " + player1.getName());
        } else {
            System.out.println(" player1 and player3 are the same age.");
        }

        if (player2.getAge() > player3.getAge()) {
            System.out.println(player2.getName() + " is older than " + player3.getName());
        } else if (player3.getAge() > player2.getAge()) {
            System.out.println(player3.getName() + " is older than " + player2.getName());
        } else {
            System.out.println(" player1 and player3 are the same age.");
        }
    }
}

