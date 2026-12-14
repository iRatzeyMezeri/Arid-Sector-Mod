package aridmod.content;

import arc.graphics.*;
import mindustry.content.StatusEffects;
import mindustry.type.*;

public class AridSectorLiquids {
    public static Liquid
        biofluid, solvent, simmer;

    public static void load() {
        biofluid = new Liquid("biofluid"){{
            color = Color.valueOf("77ab4d");
            coolant = false;
            flammability = 0.6f;
            explosiveness = 0.6f;
            viscosity = 0.6f;
        }};
        solvent = new Liquid("solvent"){{
            color = Color.valueOf("9240b3");
            coolant = false;
            flammability = 0.3f;
            heatCapacity = 0.5f;
            viscosity = 0.6f;
        }};
        simmer = new Liquid("simmer"){{
            color = Color.valueOf("b1d3e2");
            coolant = true;
            heatCapacity = 0.3f;
            temperature = 0.7f;
        }};
    }
}
