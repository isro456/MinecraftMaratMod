package net.iskander.maratmod.client;

import net.iskander.maratmod.Maratmod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Maratmod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class HealingPotionHudOverlay {
    private HealingPotionHudOverlay() {
    }

    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiOverlayEvent.Post event) {
        if (!event.getOverlay().id().equals(VanillaGuiOverlay.HOTBAR.id())) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }

        int count = countHealingPotions(player);
        GuiGraphics guiGraphics = event.getGuiGraphics();
        String text = "Зелий исцеления: " + count;

        int x = 8;
        int y = 8;
        guiGraphics.drawString(minecraft.font, text, x, y, 0xFFFFFF, true);
    }

    private static int countHealingPotions(Player player) {
        int total = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (isHealingPotion(stack)) {
                total += stack.getCount();
            }
        }
        for (ItemStack stack : player.getInventory().offhand) {
            if (isHealingPotion(stack)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private static boolean isHealingPotion(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        Item item = stack.getItem();
        if (item != Items.POTION && item != Items.SPLASH_POTION && item != Items.LINGERING_POTION) {
            return false;
        }
        Potion potion = PotionUtils.getPotion(stack);
        return potion == Potions.HEALING || potion == Potions.STRONG_HEALING;
    }
}
