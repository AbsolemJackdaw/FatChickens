package jackdaw.fatchicken.event;


import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.render.chicken.FatChickenRenderer;
import jackdaw.fatchicken.entity.render.cloth.TableClothRenderer;
import jackdaw.fatchicken.entity.render.fish.FatFishRenderer;
import jackdaw.fatchicken.entity.render.pig.FatPigRenderer;
import jackdaw.fatchicken.registry.FatChickenEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = CommonMod.ID, value = Dist.CLIENT)
public class ClientRegistry {

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FatChickenEntities.FAT_CHICKEN_ENTITY_TYPE, FatChickenRenderer::new);
        event.registerEntityRenderer(FatChickenEntities.FAT_PIG_ENTITY_TYPE, FatPigRenderer::new);
        event.registerEntityRenderer(FatChickenEntities.FAT_FISH_ENTITY_TYPE, FatFishRenderer::new);
        event.registerEntityRenderer(FatChickenEntities.CLOTHTYPE, TableClothRenderer::new);
    }
}