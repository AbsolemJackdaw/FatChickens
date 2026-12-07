package jackdaw.fatchicken.event;

import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.render.chicken.FatChickenModel;
import jackdaw.fatchicken.entity.render.chicken.FatColdChickenModel;
import jackdaw.fatchicken.entity.render.fish.FatFishModel;
import jackdaw.fatchicken.entity.render.pig.FatColdPigModel;
import jackdaw.fatchicken.entity.render.pig.FatPigModel;
import net.minecraft.client.model.animal.fish.SalmonModel;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = CommonMod.ID, value = Dist.CLIENT)
public class ModelRegistry {

    @SubscribeEvent
    public static void clientSetup(EntityRenderersEvent.RegisterLayerDefinitions event) {

        event.registerLayerDefinition(CommonMod.Models.CHICKEN, FatChickenModel::createBodyLayer);
        event.registerLayerDefinition(CommonMod.Models.CHICKEN_COLD, FatColdChickenModel::createBodyLayer);
        event.registerLayerDefinition(CommonMod.Models.PIG, FatPigModel::createBodyLayer);
        event.registerLayerDefinition(CommonMod.Models.PIG_COLD, FatColdPigModel::createBodyLayer);
        event.registerLayerDefinition(CommonMod.Models.FISH, FatFishModel::createBodyLayer);
        event.registerLayerDefinition(CommonMod.Models.FISH_SMALL, () -> FatFishModel.createBodyLayer().apply(SalmonModel.SMALL_TRANSFORMER));
        event.registerLayerDefinition(CommonMod.Models.FISH_LARGE, () -> FatFishModel.createBodyLayer().apply(SalmonModel.LARGE_TRANSFORMER));
    }
}