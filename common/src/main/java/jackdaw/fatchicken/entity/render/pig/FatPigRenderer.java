package jackdaw.fatchicken.entity.render.pig;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.FatPig;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.PigRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.pig.PigVariant;

import java.util.Map;

public class FatPigRenderer extends MobRenderer<FatPig, FatPigRenderer.FatPigRenderState, FatPigModel> {
    private final Map<PigVariant.ModelType, FatPigModel> models;

    public FatPigRenderer(EntityRendererProvider.Context context) {
        super(context, new FatPigModel(context.bakeLayer(CommonMod.Models.PIG)), 0.7F);
        this.models = bakeModels(context);
    }

    private static Map<PigVariant.ModelType, FatPigModel> bakeModels(EntityRendererProvider.Context context) {
        return Maps.newEnumMap(Map.of(
                PigVariant.ModelType.NORMAL, new FatPigModel(context.bakeLayer(CommonMod.Models.PIG)),
                PigVariant.ModelType.COLD, new FatColdPigModel(context.bakeLayer(CommonMod.Models.PIG_COLD))
        ));
    }

    @Override
    public void submit(FatPigRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.variant != null) {
            this.model = (this.models.get(state.variant.modelAndTexture().model()));
            super.submit(state, poseStack, submitNodeCollector, camera);
        }
    }

    @Override
    public Identifier getTextureLocation(FatPigRenderState state) {
        return state.variant == null ? MissingTextureAtlasSprite.getLocation() : state.variant.modelAndTexture().asset().texturePath();
    }

    @Override
    public FatPigRenderState createRenderState() {
        return new FatPigRenderState();
    }

    @Override
    public void extractRenderState(FatPig entity, FatPigRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.saddle = entity.getItemBySlot(EquipmentSlot.SADDLE).copy();
        state.variant = entity.getVariant().value();
    }

    public static class FatPigRenderState extends PigRenderState {

    }

}