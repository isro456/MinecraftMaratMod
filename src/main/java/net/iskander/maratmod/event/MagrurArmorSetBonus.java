package net.iskander.maratmod.event;

import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.item.ModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Maratmod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MagrurArmorSetBonus {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Player player = event.player;
        if (player.level().isClientSide) {
            return;
        }

        if (!hasFullMagrurSet(player)) {
            return;
        }

        // Resistance II = amplifier 1
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 220, 1, true, false, true));
    }

    private static boolean hasFullMagrurSet(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.MAGRUR_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.MAGRUR_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.MAGRUR_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.MAGRUR_BOOTS.get());
    }
}

