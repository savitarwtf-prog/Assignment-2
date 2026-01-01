package org.example.entities;

import java.util.Objects;

public class Player extends Person {
    private String position;
    public Player(String name, int age, String position) {
        super(name, age);
        this.position = position;
    }
    public Player() {}
    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public void display() {
        System.out.println(this);
    }
    @Override
    public String toString() {
        return "Player { name='" + name + "', age=" + age + ", position='" + position + "' }";
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Player player = (Player) o;
        return Objects.equals(position, player.position);
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), position);
    }
}
