package net.iskander.maratmod.item;
import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Maratmod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("tutorial_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MAGRUR.get()))
                    .title(Component.translatable("creativetab.tutorial_tab"))
                    .displayItems((pParametrs, pOutput) -> {
                        pOutput.accept(ModItems.MAGRUR.get());
                        pOutput.accept(ModItems.MAGRUR_SWORD.get());
                        pOutput.accept(ModItems.MAGRUR_PICKAXE.get());
                        pOutput.accept(ModItems.MAGRUR_HELMET.get());
                        pOutput.accept(ModItems.MAGRUR_CHESTPLATE.get());
                        pOutput.accept(ModItems.MAGRUR_LEGGINGS.get());
                        pOutput.accept(ModItems.MAGRUR_BOOTS.get());
                        pOutput.accept(ModItems.MARAT_SPAWN_EGG.get());
                        pOutput.accept(ModItems.ZHELZ_TP.get());
                        pOutput.accept(ModBlocks.SAPPHIRE_BLOCK.get());
                        pOutput.accept(ModItems.RAW_SAPPHIRE.get());
                        pOutput.accept(ModBlocks.SAPPHIRE_ORE.get());
                        pOutput.accept(ModBlocks.NETHER_SAPPHIRE_ORE.get());
                        pOutput.accept(ModBlocks.DEEPSLATE_SAPPHIRE_ORE.get());
                        pOutput.accept(ModBlocks.END_STONE_SAPPHIRE_ORE.get());
                        pOutput.accept(ModItems.ECPOCHMAK.get());
                        pOutput.accept(ModItems.CHAK_CHAK.get());
                    })
                    .build());
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
