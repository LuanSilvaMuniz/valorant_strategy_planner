package com.valorantplanner.model;

public class Agent {
    private String agentName;
    private String agentRole;

    public Agent(String nome, String role){
        this.agentName = agentName;
        this.agentRole = role;
    }

    public String getName(){
        return agentName;
    }

    public String getAgentRole(){
        return agentRole;
    }
}
