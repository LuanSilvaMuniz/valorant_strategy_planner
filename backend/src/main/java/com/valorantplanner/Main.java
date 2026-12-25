package com.valorantplanner;
import com.valorantplanner.model.*;

import static com.valorantplanner.model.AgentsSkills.AGENT_SKILLS;

private static AGENT_SKILLS;

public class Main {
    public static void main(String[] args){

        Strategy s = new Strategy("Strategy1", GameMap.ASCENT, MapSide.DEFENSE);
        s.addAgent(Agents.JETT);
        s.addAgent(Agents.OMEN);
        s.addAgent(Agents.KILLJOY);
        s.addAgent(Agents.SOVA);
        s.addAgent(Agents.KAY_O);
        s.showStrat();

    }
}
