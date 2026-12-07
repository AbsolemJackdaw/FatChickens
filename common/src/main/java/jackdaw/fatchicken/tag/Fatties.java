package jackdaw.fatchicken.tag;

import jackdaw.fatchicken.CommonMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

public class Fatties {

    public static final TagKey<EntityType<?>> TAG = TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(CommonMod.ID, "fatcap"));

    public static boolean hasFatCap(Entity tested) {
        return tested.is(TAG);
    }
}
