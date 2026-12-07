package jackdaw.fatchicken.event;

import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.FatChickenMod;
import jackdaw.fatchicken.capability.FeedInteraction;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.Random;

@EventBusSubscriber(modid = CommonMod.ID)
public class InteractAnimalEvent {

    private static final Random random = new Random();

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.EntityInteract event) {

        FeedInteraction feedInteraction = new FeedInteraction(event.getEntity(), event.getLevel(), event.getHand(), event.getTarget());
        if (event.getTarget() instanceof LivingEntity living)
            feedInteraction.runFeed(() -> living.getData(FatChickenMod.FATTIESDATA));

    }


}
