package net.iskander.maratmod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class ZhelzTpItem extends Item {
    private static final String NBT_LAST_CLICK = "LastClickGameTime";
    private static final long DOUBLE_CLICK_WINDOW_TICKS = 7L;

    public ZhelzTpItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.pass(stack);
        }

        long now = level.getGameTime();
        var tag = stack.getOrCreateTag();
        long last = tag.getLong(NBT_LAST_CLICK);

        if (now - last <= DOUBLE_CLICK_WINDOW_TICKS) {
            tag.putLong(NBT_LAST_CLICK, 0L);

            if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
                return InteractionResultHolder.fail(stack);
            }

            teleportForward((ServerPlayer) player, 10.0D);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            return InteractionResultHolder.success(stack);
        }

        tag.putLong(NBT_LAST_CLICK, now);
        return InteractionResultHolder.pass(stack);
    }

    private static void teleportForward(ServerPlayer player, double distance) {
        ServerLevel level = player.serverLevel();
        Vec3 from = player.getEyePosition();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 to = from.add(look.scale(distance));

        HitResult hit = level.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        Vec3 dest = (hit.getType() == HitResult.Type.MISS) ? to : hit.getLocation().subtract(look.scale(0.6D));

        BlockPos destBlock = BlockPos.containing(dest);
        double y = dest.y;
        if (!level.getBlockState(destBlock).getCollisionShape(level, destBlock).isEmpty()) {
            // If clipped into a block, try slightly upwards
            y = destBlock.getY() + 1.0D;
        }

        player.teleportTo(level, dest.x, y, dest.z, player.getYRot(), player.getXRot());
    }
}

