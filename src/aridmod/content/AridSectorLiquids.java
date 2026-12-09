package aridmod.content;

import arc.graphics.*;
import mindustry.content.StatusEffects;
import mindustry.type.*;

public class AridSectorLiquids {
    public static Liquid
        solvent, simmer;

    public static void load() {
        solvent = new Liquid("solvent"){{
            color = Color.valueOf("9240b3");
        }};
        simmer = new Liquid("simmer"){{
            color = Color.valueOf("b1d3e2");
        }};
    }
}
