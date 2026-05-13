package net.iskander.maratmod.event;

import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.entity.MaratEntity;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Maratmod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MaratProjectileDamageEvents {
    private static final float MARAT_FIREBALL_DAMAGE = 12.0F;

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        var source = event.getSource();
        if (!(source.getDirectEntity() instanceof SmallFireball)) {
            return;
        }
        if (!(source.getEntity() instanceof MaratEntity)) {
            return;
        }

        event.setAmount(MARAT_FIREBALL_DAMAGE);
    }
}

