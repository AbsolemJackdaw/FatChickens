package jackdaw.fatchicken.entity.render.chicken;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.FatChicken;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.chicken.ChickenVariant;

import java.util.Map;

public class FatChickenRenderer extends MobRenderer<FatChicken, FatChickenRenderer.FatChickenRenderState, FatChickenModel> {
    private final Map<ChickenVariant.ModelType, FatChickenModel> models;

    public FatChickenRenderer(EntityRendererProvider.Context context) {
        super(context, new FatChickenModel(context.bakeLayer(CommonMod.Models.CHICKEN)), 0.3F);
        this.models = bakeModels(context);

    }

    private static Map<ChickenVariant.ModelType, FatChickenModel> bakeModels(EntityRendererProvider.Context context) {
        return Maps.newEnumMap(Map.of(
                ChickenVariant.ModelType.NORMAL, new FatChickenModel(context.bakeLayer(CommonMod.Models.CHICKEN)),
                ChickenVariant.ModelType.COLD, new FatColdChickenModel(context.bakeLayer(CommonMod.Models.CHICKEN_COLD))
        ));
    }

    @Override
    public void submit(FatChickenRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.variant != null) {
            this.model = (this.models.get(state.variant.modelAndTexture().model()));
            super.submit(state, poseStack, submitNodeCollector, camera);
        }
    }

    @Override
    public Identifier getTextureLocation(FatChickenRenderState state) {
        return state.variant == null ? MissingTextureAtlasSprite.getLocation() : state.variant.modelAndTexture().asset().texturePath();
    }

    @Override
    public FatChickenRenderState createRenderState() {
        return new FatChickenRenderState();
    }


    @Override
    public void extractRenderState(FatChicken entity, FatChickenRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.variant = entity.getVariant().value();
    }

    public static class FatChickenRenderState extends ChickenRenderState {

    }

}