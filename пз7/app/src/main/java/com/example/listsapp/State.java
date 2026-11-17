package com.example.listsapp;

public class State {
    private final String name;
    private final String capital;
    private final int flag;

    public State(String name, String capital, int flag) {
        this.name = name;
        this.capital = capital;
        this.flag = flag;
    }

    public String getName() { return name; }
    public String getCapital() { return capital; }
    public int getFlag() { return flag; }
}
