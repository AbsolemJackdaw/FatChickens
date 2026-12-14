package jackdaw.fatchicken.capability;

import jackdaw.fatchicken.FatAnimalRegistry;
import jackdaw.fatchicken.tag.Fatties;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Prediction;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;

import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

public class FeedInteraction {

    private final Player player;
    private final Level level;
    private final InteractionHand hand;
    private final Entity target;
    private static final Random random = new Random();

    public FeedInteraction(Player player, Level level, InteractionHand hand, Entity target) {
        this.player = player;
        this.level = level;
        this.hand = hand;
        this.target = target;
    }

    public boolean canFeed() {
        return player.getItemInHand(hand).getItem().equals(Items.SWEET_BERRIES);
    }

    public InteractionResult runFeed(Supplier<?> fat) {
        var held = player.getItemInHand(hand);
        if (held.getItem().equals(Items.SWEET_BERRIES)) {
            if (Fatties.hasFatCap(target)) {
                if (target instanceof LivingEntity host) {
                    if (host instanceof Animal animal && animal.isBaby())
                        return InteractionResult.FAIL; //dont fatten babies
                    var test = fat.get();
                    CommonFat cap = null;
                    if ((test instanceof CommonFat fatcap)) {
                        cap = fatcap;
                    } else if (test instanceof Optional o && o.isPresent() && o.get() instanceof CommonFat fatcap) {
                        cap = fatcap;
                    } else {
                        return InteractionResult.PASS;
                    }
                    if (level.isClientSide()) {
                        for (int i = 0; i < 3; i++)
                            level.addParticle(ParticleTypes.HAPPY_VILLAGER,
                                    target.getRandomX(1.0D),
                                    target.getRandomY() + 0.5D,
                                    target.getRandomZ(1.0D),
                                    random.nextDouble() / 100d,
                                    random.nextDouble() / 100d,
                                    random.nextDouble() / 100d);
                    } else {
                        cap.feed();
                        player.swing(hand, SwingAnimation.DEFAULT, false);
                        if (!player.preventsBlockDrops())
                            held.shrink(1);
                        if (cap.isFat()) {
                            if (host.hasItemInSlot(EquipmentSlot.SADDLE) && host.isEquippableInSlot(host.getItemBySlot(EquipmentSlot.SADDLE), EquipmentSlot.SADDLE)) { //remove saddle if saddled
                                var stack = host.getItemBySlot(EquipmentSlot.SADDLE);
                                host.setItemSlot(EquipmentSlot.SADDLE, ItemStack.EMPTY);
                                host.drop(stack, true, Prediction.PREDICTED);
                            }
                            LivingEntity fatAnimal = FatAnimalRegistry.makeFattyFromSkinny(target.getType(), level);
                            fatAnimal.setPos(host.position());
                            fatAnimal.setYRot(host.getYRot());
                            fatAnimal.setXRot(host.getXRot());

                            duplicateHostToFatAnimal(host, fatAnimal);

                            host.remove(Entity.RemovalReason.DISCARDED);
                            level.addFreshEntity(fatAnimal);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    private static void duplicateHostToFatAnimal(LivingEntity host, LivingEntity fatAnimal) {
        TagValueOutput output = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
        host.save(output);
        var tag = output.buildResult();
        var holder = host.level().registryAccess();
        ValueInput input = TagValueInput.create(ProblemReporter.DISCARDING, holder, tag);
        fatAnimal.load(input);
    }
}
