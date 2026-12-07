package jackdaw.fatchicken.event;

import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.FatAnimalRegistry;
import jackdaw.fatchicken.FatChickenMod;
import jackdaw.fatchicken.capability.FeedInteraction;
import jackdaw.fatchicken.entity.FatPig;
import jackdaw.fatchicken.tag.Fatties;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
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
