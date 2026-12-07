package jackdaw.fatchicken.events;

import jackdaw.fatchicken.FatAnimalRegistry;
import jackdaw.fatchicken.capability.CommonFat;
import jackdaw.fatchicken.capability.FabricFat;
import jackdaw.fatchicken.capability.FeedInteraction;
import jackdaw.fatchicken.tag.Fatties;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

import java.util.Random;

public class FeedAnimalsEvent {
    private static final Random rand = new Random();

    public static void register() {
        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            FeedInteraction feedInteraction = new FeedInteraction(player, level, hand, entity);
            if (entity instanceof LivingEntity living)
                return feedInteraction.runFeed(() -> FabricFat.get(living));
            return InteractionResult.PASS;
        });
    }
}
