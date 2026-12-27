package com.valorantplanner;
import com.valorantplanner.loader.*;
import com.valorantplanner.model.*;
import java.util.List;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException{

        AgentLoader loader = new AgentLoader();
        List<Agent> agents = loader.loadAgents();

        for(Agent agent : agents){
            agent.showAgentData();
            System.out.println();
        }
    }
}
