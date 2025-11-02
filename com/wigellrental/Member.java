package com.wigellrental;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private String level;
    private List<String> history;

    public Member() {
    }

    public Member(String id, String name, String level) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.history = new ArrayList<>();
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public List<String> getHistory() {
        return new ArrayList<>(history);
    }

    public void addToHistory(String rentalInfo) {
        history.add(rentalInfo);
    }

    public void clearHistory() {
        history.clear();
    }

    public PricePolicy getPricePolicy() {
        return switch (level.toLowerCase()) {
            case "student" -> new StudentPricePolicy();
            case "senior" -> new SeniorPricePolicy();
            default -> new StandardPricePolicy();
        };
    }

    @Override
    public String toString() {
        return "Medlem {" +
                "id='" + id + '\'' +
                ", namn='" + name + '\'' +
                ", nivå='" + level + '\'' +
                ", historik=" + history.toString() + " uthyrningar" +
                '}';

    }
}