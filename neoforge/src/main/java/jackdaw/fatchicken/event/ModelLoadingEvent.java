package jackdaw.fatchicken.event;

import jackdaw.fatchicken.CommonMod;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;

@EventBusSubscriber(modid = CommonMod.ID, value = Dist.CLIENT)
public class ModelLoadingEvent {

    public static final StandaloneModelKey<QuadCollection> CLOTH_KEY = new StandaloneModelKey<>(
            () -> CommonMod.CLOTH_DEBUG
    );

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerAdditional(ModelEvent.RegisterStandalone event) {
        event.register(
                CLOTH_KEY,
                SimpleUnbakedStandaloneModel.quadCollection(
                        CommonMod.Models.TABLECLOTH
                )
        );
    }
}
