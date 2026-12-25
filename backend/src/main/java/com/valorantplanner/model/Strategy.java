package com.valorantplanner.model;
import java.util.ArrayList;
import java.util.List;

public class Strategy {

    private String strategyName;
    private List<Agents> agents = new ArrayList<>();
    private GameMap gamaMap;
    private MapSide mapSide;

    public Strategy(String strategyName, GameMap gamaMap, MapSide mapSide){
        this.strategyName = strategyName;
        this.gamaMap = gamaMap;
        this.mapSide = mapSide;
    }

    public boolean addAgent(Agents agent){
        return agents.add(agent);
    }

    public void showStrat(){
        System.out.println("Strat name: " + strategyName);
        System.out.println("Map: " + gamaMap);
        System.out.println("Mapside: " + mapSide);
        System.out.println("Agents: " + agents);
    }

}
