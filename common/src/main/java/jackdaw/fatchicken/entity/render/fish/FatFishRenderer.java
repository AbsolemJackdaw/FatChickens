package jackdaw.fatchicken.entity.render.fish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.FatFish;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.SalmonRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.fish.Salmon;

public class FatFishRenderer extends MobRenderer<FatFish, FatFishRenderer.FatFishRenderState, FatFishModel> {
    private static final Identifier FISH_LOCATION = Identifier.withDefaultNamespace("textures/entity/fish/salmon.png");

    private final FatFishModel smallSalmonModel;
    private final FatFishModel mediumSalmonModel;
    private final FatFishModel largeSalmonModel;

    public FatFishRenderer(EntityRendererProvider.Context context) {
        super(context, new FatFishModel(context.bakeLayer(CommonMod.Models.FISH)), 0.4F);
        this.smallSalmonModel = new FatFishModel(context.bakeLayer(CommonMod.Models.FISH_SMALL));
        this.mediumSalmonModel = new FatFishModel(context.bakeLayer(CommonMod.Models.FISH));
        this.largeSalmonModel = new FatFishModel(context.bakeLayer(CommonMod.Models.FISH_LARGE));
    }

    @Override
    public FatFishRenderState createRenderState() {
        return new FatFishRenderState();
    }

    @Override
    public Identifier getTextureLocation(FatFishRenderState fatFishRenderState) {
        return FISH_LOCATION;
    }

    public void extractRenderState(FatFish entity, FatFishRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.variant = entity.getVariant();
    }

    protected void setupRotations(FatFishRenderState state, PoseStack poseStack, float bodyRot, float entityScale) {
        super.setupRotations(state, poseStack, bodyRot, entityScale);
        float amplitudeMultiplier = 1.0F;
        float angleMultiplier = 1.0F;
        if (!state.isInWater) {
            amplitudeMultiplier = 1.3F;
            angleMultiplier = 1.7F;
        }

        float bodyZRot = amplitudeMultiplier * 4.3F * Mth.sin((double) (angleMultiplier * 0.6F * state.ageInTicks));
        poseStack.mulPose(Axis.YP.rotationDegrees(bodyZRot));
        if (!state.isInWater) {
            poseStack.translate(0.2F, 0.1F, 0.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        }

    }

    public void submit(FatFishRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        FatFishModel model;
        switch (state.variant) {
            case SMALL -> model = this.smallSalmonModel;
            case MEDIUM -> model = this.mediumSalmonModel;
            case LARGE -> model = this.largeSalmonModel;
            default -> throw new MatchException((String) null, (Throwable) null);
        }

        this.model = model;
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    public static class FatFishRenderState extends SalmonRenderState {
        public Salmon.Variant variant;

        public FatFishRenderState() {
            this.variant = Salmon.Variant.MEDIUM;
        }
    }
}