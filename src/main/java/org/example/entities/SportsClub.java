package org.example.entities;
public class SportsClub {
    private String clubName;
    private Sport sport;
    private Player player;
    public SportsClub(String clubName, Sport sport, Player player) {
        this.clubName = clubName;
        this.sport = sport;
        this.player = player;
    }
    public String getClubName() {
        return clubName;
    }
    public void setClubName(String clubName) {
        this.clubName = clubName;
    }
    public Sport getSport() {
        return sport;
    }
    public void setSport(Sport sport) {
        this.sport = sport;
    }
    public Player getPlayer() {
        return player;
    }
    public void setPlayer(Player player) {
        this.player = player;
    }
    public void display() {
        System.out.println("Club: " + clubName);
        sport.display();
        player.display();
    }
}
