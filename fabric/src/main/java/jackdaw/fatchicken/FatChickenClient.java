package jackdaw.fatchicken;

import jackdaw.fatchicken.entity.render.chicken.FatChickenModel;
import jackdaw.fatchicken.entity.render.chicken.FatChickenRenderer;
import jackdaw.fatchicken.entity.render.chicken.FatColdChickenModel;
import jackdaw.fatchicken.entity.render.cloth.TableClothRenderer;
import jackdaw.fatchicken.entity.render.fish.FatFishModel;
import jackdaw.fatchicken.entity.render.fish.FatFishRenderer;
import jackdaw.fatchicken.entity.render.pig.FatColdPigModel;
import jackdaw.fatchicken.entity.render.pig.FatPigModel;
import jackdaw.fatchicken.entity.render.pig.FatPigRenderer;
import jackdaw.fatchicken.registry.FatChickenEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.animal.fish.SalmonModel;

public class FatChickenClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
//        ModelLoadingPlugin.register(context -> context.addModel(CommonMod.Models.TABLECLOTH));
//        CommonMod.Models.LOADER_SPECIFIC_MODEL = () -> ((FabricBakedModelManager) Minecraft.getInstance().getModelManager()).getModel(CommonMod.Models.TABLECLOTH_RESLOC);

        EntityRendererRegistry.register(FatChickenEntities.FAT_CHICKEN_ENTITY_TYPE, FatChickenRenderer::new);
        EntityRendererRegistry.register(FatChickenEntities.FAT_PIG_ENTITY_TYPE, FatPigRenderer::new);
        EntityRendererRegistry.register(FatChickenEntities.FAT_FISH_ENTITY_TYPE, FatFishRenderer::new);
        EntityRendererRegistry.register(FatChickenEntities.CLOTHTYPE, TableClothRenderer::new);

        ModelLayerRegistry.registerModelLayer(CommonMod.Models.CHICKEN, FatChickenModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.CHICKEN_COLD, FatColdChickenModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.PIG, FatPigModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.PIG_COLD, FatColdPigModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.FISH, FatFishModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.FISH_LARGE, () -> FatFishModel.createBodyLayer().apply(SalmonModel.LARGE_TRANSFORMER));
        ModelLayerRegistry.registerModelLayer(CommonMod.Models.FISH_SMALL, () -> FatFishModel.createBodyLayer().apply(SalmonModel.SMALL_TRANSFORMER));
    }
}
