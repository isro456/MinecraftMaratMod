package net.iskander.maratmod.quiz;

import net.iskander.maratmod.Maratmod;
import net.iskander.maratmod.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = Maratmod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MaratQuizManager {
    private static final Map<UUID, Quiz> ACTIVE = new ConcurrentHashMap<>();
    private static final Random RNG = new Random();

    private record Quiz(String question, String[] options, String correctToken) {
    }

    public static void startQuiz(ServerPlayer player) {
        Quiz quiz = randomQuiz();
        ACTIVE.put(player.getUUID(), quiz);

        player.sendSystemMessage(Component.literal("Вопрос по интегралам: " + quiz.question));
        player.sendSystemMessage(Component.literal(
                "Варианты: A) " + quiz.options[0] + " | B) " + quiz.options[1] + " | C) " + quiz.options[2]
        ));
        player.sendSystemMessage(Component.literal("Ответь буквой (A/B/C) или текстом варианта."));
    }

    public static void startQuiz(Player player) {
        if (player instanceof ServerPlayer sp) {
            startQuiz(sp);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (event.player.level().isClientSide) return;

        if (!ACTIVE.containsKey(event.player.getUUID())) return;

        // Slowness X = amplifier 9
        event.player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 9, true, false, true));
    }

    @SubscribeEvent
    public static void onChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();
        Quiz quiz = ACTIVE.get(player.getUUID());
        if (quiz == null) {
            return;
        }

        String msg = event.getMessage().getString();

        event.setCanceled(true);

        String token = msg.trim().toUpperCase(Locale.ROOT);
        boolean correct = token.equals(quiz.correctToken);

        if (correct) {
            ACTIVE.remove(player.getUUID());
            player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            player.getInventory().add(new ItemStack(ModItems.ECPOCHMAK.get(), 1));

            MinecraftServer server = player.getServer();
            if (server != null) {
                server.getPlayerList().broadcastSystemMessage(
                        Component.literal("Не расслабляйся, " + player.getGameProfile().getName()),
                        false
                );
            }
            return;
        }

        ACTIVE.remove(player.getUUID());
        MinecraftServer server = player.getServer();
        if (server != null) {
            server.getPlayerList().broadcastSystemMessage(
                    Component.literal("Позорище " + player.getGameProfile().getName()),
                    false
            );
        }
        player.kill();
    }

    private static Quiz randomQuiz() {
        Quiz[] quizzes = new Quiz[]{
                new Quiz(
                        "∫ x dx = ?",
                        new String[]{"x^2/2 + C", "2x + C", "ln(x) + C"},
                        "A"
                ),
                new Quiz(
                        "∫ 1 dx = ?",
                        new String[]{"x + C", "1/x + C", "ln(x) + C"},
                        "A"
                ),
                new Quiz(
                        "∫ 2x dx = ?",
                        new String[]{"x^2 + C", "2x^2 + C", "ln(x) + C"},
                        "A"
                ),
                new Quiz(
                        "∫ cos(x) dx = ?",
                        new String[]{"sin(x) + C", "-sin(x) + C", "cos(x) + C"},
                        "A"
                ),
                new Quiz(
                        "∫ sin(x) dx = ?",
                        new String[]{"-cos(x) + C", "cos(x) + C", "tan(x) + C"},
                        "A"
                ),
                new Quiz(
                        "∫ 1/x dx = ?",
                        new String[]{"ln|x| + C", "x + C", "1/x^2 + C"},
                        "A"
                )
        };

        return quizzes[RNG.nextInt(quizzes.length)];
    }
}
