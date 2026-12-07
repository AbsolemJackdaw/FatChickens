package jackdaw.fatchicken;

import jackdaw.fatchicken.events.FeedAnimalsEvent;
import jackdaw.fatchicken.registry.FatChickenAttributes;
import jackdaw.fatchicken.registry.FatChickenBlocks;
import jackdaw.fatchicken.registry.FatChickenEntities;
import jackdaw.fatchicken.registry.FatChickenItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;

public class FatChicken implements ModInitializer {
    @Override
    public void onInitialize() {
        FatChickenBlocks.register();
        FatChickenEntities.register();
        FatChickenItems.register();
        FatChickenAttributes.register();
        FeedAnimalsEvent.register();
        CommonMod.RegisterFatties.init();

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(content -> {
            CommonMod.Items.food.forEach(content::accept);
            CommonMod.Items.rawFood.forEach(content::accept);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(content -> {
            content.accept(CommonMod.Items.TABLE_CLOTH);
        });
    }
}
