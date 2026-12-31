package com.valorantplanner.loader;

import java.util.List;
import java.io.IOException;
import com.valorantplanner.model.Agent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DisplayAgents {

    public static void displayAgents() throws IOException {

        List<Agent> agents = AgentLoader.loadAgents();

        for(Agent agent : agents){
            agent.showAgentData();
            System.out.println();
        }

    }

    public static void displayAgentByRole(String role) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("role").asText().equalsIgnoreCase(role)){
                System.out.println(mapper.treeToValue(item, Agent.class).getName());
                found = true;
            }
        }

        if(!found){
            System.out.println("Role not found!");
        }
    }

    public static void displayAgentByName(String name) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("name").asText().equalsIgnoreCase(name)){
                mapper.treeToValue(item, Agent.class).showAgentData();
                found = true;
            }
        }

        if(!found){
            System.out.println("Agent not found!");
        }
    }

    public static void displayAgentById(int id) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("id").asInt() == id){
                mapper.treeToValue(item, Agent.class).showAgentData();
                found = true;
            }
        }

        if(!found){
            System.out.println("Id not found!");
        }
    }


    public static void displayAgentsDuelist() throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("role").asText().equalsIgnoreCase("duelist")){
                System.out.println(mapper.treeToValue(item, Agent.class).getName());
                found = true;
            }
        }

        if(!found){
            System.out.println("Agent not found.");
        }
    }

    public static void displayAgentsController() throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("role").asText().equalsIgnoreCase("controller")){
                System.out.println(mapper.treeToValue(item, Agent.class).getName());
                found = true;
            }
        }

        if(!found){
            System.out.println("Agent not found.");
        }
    }

    public static void displayAgentInitiator() throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("role").asText().equalsIgnoreCase("initiator")){
                System.out.println(mapper.treeToValue(item, Agent.class).getName());
                found = true;
            }
        }

        if(!found){
            System.out.println("Agent not found.");
        }
    }

    public static void displayAgentSentinel() throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Agent> agents = AgentLoader.loadAgents();
        JsonNode root = mapper.valueToTree(agents);
        boolean found = false;

        for(JsonNode item : root){
            if(item.path("role").asText().equalsIgnoreCase("sentinel")){
                System.out.println(mapper.treeToValue(item, Agent.class).getName());
                found = true;
            }
        }

        if(!found){
            System.out.println("Agent not found.");
        }
    }
}
