package aridmod.entities.abilities;

import arc.*;
import arc.graphics.*;
import arc.math.*;
import arc.scene.ui.layout.*;
import arc.util.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.abilities.Ability;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;

import static mindustry.Vars.*;

public class StationaryStatusAbility extends Ability {
    public StatusEffect effect;
    public float duration = 60, reload = 100;
    public boolean onShoot = false;

    protected float timer;

    StationaryStatusAbility(){}

    public StationaryStatusAbility(StatusEffect effect, float duration, float reload){
        this.duration = duration;
        this.reload = reload;
        this.effect = effect;
    }

    @Override
    public void update(Unit unit){
        timer += Time.delta;

        if(timer >= reload && (!onShoot || unit.isShooting)){
            timer = 0f;
        }
    }
}
