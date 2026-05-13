package net.iskander.maratmod.entity;

import net.iskander.maratmod.quiz.MaratQuizManager;
import net.iskander.maratmod.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;

public class MaratEntity extends PathfinderMob {
    private long lastQuizGameTime = -999999L;
    private long lastFireballGameTime = -999999L;
    private final ArrayDeque<Long> witherSummonQueue = new ArrayDeque<>();

    public MaratEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 700.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                // Piglin brute (armed) deals ~13 on Normal.
                .add(Attributes.ATTACK_DAMAGE, 13.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    public static boolean checkMaratSpawnRules(EntityType<MaratEntity> type, ServerLevelAccessor level, MobSpawnType spawnType,
                                              BlockPos pos, RandomSource random) {
        // Extremely rare spawn on mushroom fields via biome spawner.
        // 1/200 per spawn attempt (tune as needed).
        if (random.nextInt(200) != 0) {
            return false;
        }
        return Mob.checkMobSpawnRules(type, level, spawnType, pos, random);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MaratMeleeAttackGoal(this, 1.1D, false));
        this.goalSelector.addGoal(7, new RandomStrollGoal(this, 0.9D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    private static class MaratMeleeAttackGoal extends MeleeAttackGoal {
        private static final double ATTACK_REACH_BLOCKS = 5.0D;

        public MaratMeleeAttackGoal(PathfinderMob mob, double speedModifier, boolean followEvenIfNotSeen) {
            super(mob, speedModifier, followEvenIfNotSeen);
        }

        @Override
        protected double getAttackReachSqr(LivingEntity target) {
            // Default mobs are ~3 blocks; we want 5 blocks.
            return (ATTACK_REACH_BLOCKS * ATTACK_REACH_BLOCKS) + target.getBbWidth();
        }
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean did = super.doHurtTarget(target);
        if (!did) {
            return false;
        }
        if (!this.level().isClientSide && target instanceof Player player) {
            long now = this.level().getGameTime();
            if (now - lastQuizGameTime >= 20L * 30L) { // 30s cooldown
                lastQuizGameTime = now;
                MaratQuizManager.startQuiz(player);
            }
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide) {
            return;
        }

        // Prevent withers from ever targeting Marat.
        for (var wither : this.level().getEntitiesOfClass(net.minecraft.world.entity.boss.wither.WitherBoss.class,
                this.getBoundingBox().inflate(64.0D))) {
            if (wither.getTarget() == this) {
                wither.setTarget(null);
            }
        }

        long now = this.level().getGameTime();

        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && now - lastFireballGameTime >= 20L * 10L) {
            lastFireballGameTime = now;
            shootFireballAt(target);
        }

        while (!witherSummonQueue.isEmpty() && now >= witherSummonQueue.peekFirst()) {
            witherSummonQueue.pollFirst();
            summonWither();
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean did = super.hurt(source, amount);
        if (did && !this.level().isClientSide) {
            // Every hit schedules a wither in 2 minutes; multiple hits queue multiple summons.
            this.witherSummonQueue.addLast(this.level().getGameTime() + 20L * 120L);
        }
        return did;
    }

    @Override
    public MobType getMobType() {
        return MobType.UNDEFINED;
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        this.spawnAtLocation(new ItemStack(ModItems.ZHELZ_TP.get(), 1));
    }

    private void shootFireballAt(LivingEntity target) {
        Vec3 from = this.getEyePosition();
        Vec3 to = target.getEyePosition();
        Vec3 dir = to.subtract(from).normalize();

        SmallFireball fireball = new SmallFireball(this.level(), this, dir.x, dir.y, dir.z);
        fireball.setPos(from.x + dir.x * 0.5D, from.y + 0.2D, from.z + dir.z * 0.5D);
        this.level().addFreshEntity(fireball);
    }

    private void summonWither() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        var wither = EntityType.WITHER.create(serverLevel);
        if (wither == null) {
            return;
        }

        wither.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        serverLevel.addFreshEntity(wither);
    }
}
