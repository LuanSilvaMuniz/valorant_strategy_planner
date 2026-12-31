package com.valorantplanner.model;

public class Agent {
    private int id;
    private String name;
    private String role;

    public Agent(){}

    public Agent(String name, String role){
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setRole(String role){
        this.role = role;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName(){ return name; }

    public String getRole(){ return role; }

    public void showAgentData(){
        System.out.println("Agent: " + name);
        System.out.println("Role: " + role);
    }
}
