package org.example.entities;

import java.util.Objects;
public class Sport {
    private String name;
    private int teamSize;
    public Sport(String name, int teamSize) {
        this.name = name;
        this.teamSize = teamSize;
    }
    public Sport() {}
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getTeamSize() {
        return teamSize;
    }
    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
    public void display() {
        System.out.println(this);
    }
    @Override
    public String toString() {
        return "Sport { name='" + name + "', teamSize=" + teamSize + " }";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sport)) return false;
        Sport sport = (Sport) o;
        return teamSize == sport.teamSize && Objects.equals(name, sport.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, teamSize);
    }
}
