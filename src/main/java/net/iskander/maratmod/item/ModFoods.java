package net.iskander.maratmod.item;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
public class ModFoods {
    public static final FoodProperties ECPOCHMAK = new FoodProperties.Builder()
            .nutrition(6)
            .fast()
            .saturationMod(1.2f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 1), 1f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 1), 1f)
            .build();
    public static final FoodProperties CHAK_CHAK = new FoodProperties.Builder()
            .nutrition(4)
            .saturationMod(1.2f)
            .alwaysEat()
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 3), 1.0f)
            .build();
}