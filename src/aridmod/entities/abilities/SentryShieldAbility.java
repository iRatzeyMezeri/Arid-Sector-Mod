package aridmod.entities.abilities;

import mindustry.entities.abilities.ShieldArcAbility;
import mindustry.gen.Unit;
import mindustry.type.StatusEffect;

public class SentryShieldAbility extends ShieldArcAbility {

    public StatusEffect enabledStatus;
    @Override
    public void update(Unit unit){
        if(!unit.hasEffect(enabledStatus)){
            data = -1;
        }
        super.update(unit);
    }
}
