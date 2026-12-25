package com.valorantplanner.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgentsSkills {

    private static final Map<Agents, List<Skills>> AGENT_SKILLS = new HashMap();

    static {
        // ASTRA
        AGENT_SKILLS.put(Agents.ASTRA, List.of(
                Skills.GRAVITY_WELL,
                Skills.NOVA_PULSE,
                Skills.NEBULA,
                Skills.ASTRAL_FORM
        ));

        // BREACH
        AGENT_SKILLS.put(Agents.BREACH, List.of(
                Skills.AFTERSHOCK,
                Skills.FLASHPOINT,
                Skills.FAULT_LINE,
                Skills.ROLLING_THUNDER
        ));

        // BRIMSTONE
        AGENT_SKILLS.put(Agents.BRIMSTONE, List.of(
                Skills.INCENDIARY,
                Skills.SKY_SMOKE,
                Skills.STIM_BEACON,
                Skills.ORBITAL_STRIKE
        ));

        // CHAMBER
        AGENT_SKILLS.put(Agents.CHAMBER, List.of(
                Skills.RENDEZVOUS,
                Skills.TRADEMARK,
                Skills.HEADHUNTER,
                Skills.TOUR_DE_FORCE
        ));

        // CLOVE
        AGENT_SKILLS.put(Agents.CLOVE, List.of(
                Skills.PICK_ME_UP,
                Skills.MEDDLE,
                Skills.RUSE,
                Skills.NOT_DEAD_YET
        ));

        // CYPHER
        AGENT_SKILLS.put(Agents.CYPHER, List.of(
                Skills.TRAPWIRE,
                Skills.CYBER_CAGE,
                Skills.SPYCAM,
                Skills.NEURAL_THEFT
        ));

        // DEADLOCK
        AGENT_SKILLS.put(Agents.DEADLOCK, List.of(
                Skills.GRAVNET,
                Skills.SONIC_SENSOR,
                Skills.BARRIER_MESH,
                Skills.ANNIHILATION
        ));

        // FADE
        AGENT_SKILLS.put(Agents.FADE, List.of(
                Skills.PROWLER,
                Skills.SEIZE,
                Skills.HAUNT,
                Skills.NIGHTFALL
        ));

        // GEKKO
        AGENT_SKILLS.put(Agents.GEKKO, List.of(
                Skills.WINGMAN,
                Skills.DIZZY,
                Skills.MOSH_PIT,
                Skills.THRASH
        ));

        // HARBOR
        AGENT_SKILLS.put(Agents.HARBOR, List.of(
                Skills.HIGH_TIDE,
                Skills.COVE,
                Skills.CASCADE,
                Skills.RECKONING
        ));

        // ISO
        AGENT_SKILLS.put(Agents.ISO, List.of(
                Skills.CONTINGENCY,
                Skills.UNDERCUT,
                Skills.DOUBLE_TAP,
                Skills.KILL_CONTRACT
        ));

        // JETT
        AGENT_SKILLS.put(Agents.JETT, List.of(
                Skills.CLOUDBURST,
                Skills.UPDRAFT,
                Skills.TAILWIND,
                Skills.BLADE_STORM
        ));

        // KAY/O
        AGENT_SKILLS.put(Agents.KAY_O, List.of(
                Skills.FRAG_MENT,
                Skills.FLASH_DRIVE,
                Skills.ZERO_POINT,
                Skills.NULL_CMD
        ));

        // KILLJOY
        AGENT_SKILLS.put(Agents.KILLJOY, List.of(
                Skills.NANOSWARM,
                Skills.ALARMBOT,
                Skills.TURRET,
                Skills.LOCKDOWN
        ));

        // MIKS
        AGENT_SKILLS.put(Agents.MIKS, List.of(
                Skills.M_UPRISING,
                Skills.M_PULSE,
                Skills.M_SMOKE,
                Skills.M_CRESCENDO
        ));

        // NEON
        AGENT_SKILLS.put(Agents.NEON, List.of(
                Skills.FAST_LANE,
                Skills.RELAY_BOLT,
                Skills.HIGH_GEAR,
                Skills.OVERDRIVE
        ));

        // OMEN
        AGENT_SKILLS.put(Agents.OMEN, List.of(
                Skills.SHROUDED_STEP,
                Skills.PARANOIA,
                Skills.DARK_COVER,
                Skills.FROM_THE_SHADOWS
        ));

        // PHOENIX
        AGENT_SKILLS.put(Agents.PHOENIX, List.of(
                Skills.BLAZE,
                Skills.CURVEBALL,
                Skills.HOT_HANDS,
                Skills.RUN_IT_BACK
        ));

        // RAZE
        AGENT_SKILLS.put(Agents.RAZE, List.of(
                Skills.BOOM_BOT,
                Skills.BLAST_PACK,
                Skills.PAINT_SHELLS,
                Skills.SHOWSTOPPER
        ));

        // REYNA
        AGENT_SKILLS.put(Agents.REYNA, List.of(
                Skills.LEER,
                Skills.DEVOUR,
                Skills.DISMISS,
                Skills.EMPRESS
        ));

        // SAGE
        AGENT_SKILLS.put(Agents.SAGE, List.of(
                Skills.BARRIER_ORB,
                Skills.SLOW_ORB,
                Skills.HEALING_ORB,
                Skills.RESURRECTION
        ));

        // SKYE
        AGENT_SKILLS.put(Agents.SKYE, List.of(
                Skills.REGROWTH,
                Skills.TRAILBLAZER,
                Skills.GUIDING_LIGHT,
                Skills.SEEKERS
        ));

        // SOVA
        AGENT_SKILLS.put(Agents.SOVA, List.of(
                Skills.OWL_DRONE,
                Skills.SHOCK_BOLT,
                Skills.RECON_BOLT,
                Skills.HUNTERS_FURY
        ));

        // TEJO
        AGENT_SKILLS.put(Agents.TEJO, List.of(
                Skills.SPECIAL_DELIVERY,
                Skills.STEALTH_DRONE,
                Skills.GUIDED_SALVO,
                Skills.ARMAGEDDON
        ));

        // VETO
        AGENT_SKILLS.put(Agents.VETO, List.of(
                Skills.CHOKE_HOLD,
                Skills.CROSSCUT,
                Skills.INTERCEPTOR,
                Skills.EVOLUTION
        ));

        // VIPER
        AGENT_SKILLS.put(Agents.VIPER, List.of(
                Skills.SNAKE_BITE,
                Skills.POISON_CLOUD,
                Skills.TOXIC_SCREEN,
                Skills.VIPERS_PIT
        ));

        // VYSE
        AGENT_SKILLS.put(Agents.VYSE, List.of(
                Skills.ARC_ROSE,
                Skills.SHEAR,
                Skills.RAZORVINE,
                Skills.STEEL_GARDEN
        ));

        // WAYLAY
        AGENT_SKILLS.put(Agents.WAYLAY, List.of(
                Skills.SATCHEL,
                Skills.LIGHT_SPEED,
                Skills.RECKONING_WAYLAY,
                Skills.CONVERGENT_PATHS
        ));

        // YORU
        AGENT_SKILLS.put(Agents.YORU, List.of(
                Skills.FAKEOUT,
                Skills.GATECRASH,
                Skills.BLINDSIDE,
                Skills.DIMENSIONAL_DRIFT
        ));
    }

    public static List<Skills> getSkills(Agents agent) {
        return AGENT_SKILLS.getOrDefault(agent, List.of());
    }
}
