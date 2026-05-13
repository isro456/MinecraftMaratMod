package net.iskander.maratmod.item;
import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Maratmod.MOD_ID);
    public static final RegistryObject<Item> MAGRUR = ITEMS.register("magrur",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_SAPPHIRE = ITEMS.register("raw_sapphire",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ECPOCHMAK = ITEMS.register("ecpochmak",
            () -> new Item(new Item.Properties().food(ModFoods.ECPOCHMAK)));
    public static final RegistryObject<Item> CHAK_CHAK = ITEMS.register("chak_chak",
            () -> new Item(new Item.Properties().food(ModFoods.CHAK_CHAK)));

    public static final RegistryObject<Item> MAGRUR_SWORD = ITEMS.register("magrur_sword",
            () -> new MagrurSwordItem(MagrurToolTier.INSTANCE, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> MAGRUR_PICKAXE = ITEMS.register("magrur_pickaxe",
            () -> new PickaxeItem(MagrurToolTier.INSTANCE, 1, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> MAGRUR_HELMET = ITEMS.register("magrur_helmet",
            () -> new ArmorItem(MagrurArmorMaterial.INSTANCE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> MAGRUR_CHESTPLATE = ITEMS.register("magrur_chestplate",
            () -> new ArmorItem(MagrurArmorMaterial.INSTANCE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> MAGRUR_LEGGINGS = ITEMS.register("magrur_leggings",
            () -> new ArmorItem(MagrurArmorMaterial.INSTANCE, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> MAGRUR_BOOTS = ITEMS.register("magrur_boots",
            () -> new ArmorItem(MagrurArmorMaterial.INSTANCE, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> MARAT_SPAWN_EGG = ITEMS.register("marat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MARAT, 0x2E8B57, 0xC49A6C, new Item.Properties()));

    public static final RegistryObject<Item> ZHELZ_TP = ITEMS.register("zhelz_tp",
            () -> new ZhelzTpItem(new Item.Properties().durability(1000)));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
