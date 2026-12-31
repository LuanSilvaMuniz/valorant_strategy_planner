package com.valorantplanner;
import com.valorantplanner.loader.*;
import com.valorantplanner.model.*;

import java.util.List;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException{

        DisplayAgents.displayAgentByName("Astra");
        DisplayAgents.displayAgentByName("jdisoajdaois");

        System.out.println();

        DisplayAgents.displayAgentById(17);
        DisplayAgents.displayAgentById(0);

    }
}
