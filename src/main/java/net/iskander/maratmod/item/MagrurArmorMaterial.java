package net.iskander.maratmod.item;

import net.iskander.maratmod.Maratmod;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;

public class MagrurArmorMaterial implements ArmorMaterial {
    public static final MagrurArmorMaterial INSTANCE = new MagrurArmorMaterial();

    private static final int DURABILITY_MULTIPLIER = 33;
    private static final EnumMap<ArmorItem.Type, Integer> BASE_DURABILITY = new EnumMap<>(ArmorItem.Type.class);
    private static final EnumMap<ArmorItem.Type, Integer> DEFENSE = new EnumMap<>(ArmorItem.Type.class);

    static {
        // Vanilla base durability values (boots/leggings/chestplate/helmet): 13/15/16/11
        BASE_DURABILITY.put(ArmorItem.Type.BOOTS, 13);
        BASE_DURABILITY.put(ArmorItem.Type.LEGGINGS, 15);
        BASE_DURABILITY.put(ArmorItem.Type.CHESTPLATE, 16);
        BASE_DURABILITY.put(ArmorItem.Type.HELMET, 11);

        DEFENSE.put(ArmorItem.Type.BOOTS, 3);
        DEFENSE.put(ArmorItem.Type.LEGGINGS, 6);
        DEFENSE.put(ArmorItem.Type.CHESTPLATE, 8);
        DEFENSE.put(ArmorItem.Type.HELMET, 3);
    }

    private MagrurArmorMaterial() {
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return BASE_DURABILITY.getOrDefault(type, 0) * DURABILITY_MULTIPLIER;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return DEFENSE.getOrDefault(type, 0);
    }

    @Override
    public int getEnchantmentValue() {
        return 10;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_DIAMOND;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(ModItems.MAGRUR.get());
    }

    @Override
    public String getName() {
        return Maratmod.MOD_ID + ":magrur";
    }

    @Override
    public float getToughness() {
        return 2.0f;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.0f;
    }
}
