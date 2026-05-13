package net.iskander.maratmod.client;

import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.entity.MaratEntity;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MaratRenderer extends HumanoidMobRenderer<MaratEntity, PlayerModel<MaratEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Maratmod.MOD_ID, "textures/entity/marat.png");

    public MaratRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(MaratEntity entity) {
        return TEXTURE;
    }
}

