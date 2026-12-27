package com.valorantplanner.loader;
import com.fasterxml.jackson.core.type.TypeReference;
import com.valorantplanner.model.*;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;

public class AgentLoader {
    public static List<Agent> loadAgents() throws IOException {

        ObjectMapper mapper = new ObjectMapper(); //create the mapper
        InputStream input = AgentLoader.class.getResourceAsStream("/data/agents.json");

        List<Agent> agents = mapper.readValue(input, new TypeReference<List<Agent>>() {});

        return agents;
    }
}
