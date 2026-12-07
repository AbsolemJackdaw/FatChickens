package jackdaw.fatchicken.entity.render.cloth;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import jackdaw.fatchicken.CommonMod;
import jackdaw.fatchicken.entity.TableCloth;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class TableClothRenderer extends EntityRenderer<TableCloth, TableClothRenderState> {
    private final ItemModelResolver resolver;

    public TableClothRenderer(EntityRendererProvider.Context context) {
        super(context);
        resolver = context.getItemModelResolver();
    }

    @Override
    public TableClothRenderState createRenderState() {
        return new TableClothRenderState();
    }

    @Override
    public void extractRenderState(TableCloth entity, TableClothRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
        reusedState.direction = entity.getDirection();
        var id = Identifier.fromNamespaceAndPath(CommonMod.ID, CommonMod.CLOTH.concat("_model"));
        var model = new ItemStack(Items.STICK);
        model.set(DataComponents.ITEM_MODEL, id);
        resolver.updateForTopItem(reusedState.clothState, model, ItemDisplayContext.NONE, entity.level(), null, (int) entity.blockPosition().asLong());
    }

    @Override
    public void submit(TableClothRenderState cloth, PoseStack stack, SubmitNodeCollector nodeCollector, CameraRenderState cameraRenderState) {
        super.submit(cloth, stack, nodeCollector, cameraRenderState);
        stack.pushPose();

        Direction direction = cloth.getDirection();
//        stack.translate(0, (double) direction.getStepY() * (double) 0.46875F, 0);
        float xRot = 0;
        float yRot = 0;
        float zRot = 0;
        double zOffset = 0D;
        double xOffset = 0D;
        double yOffset = 0D;
        if (direction.getAxis().isHorizontal()) {
            xRot = direction.getStepZ() * 90F;
            yRot = 0.0F;
            zRot = direction.getStepX() * -90F;
            zOffset = (double)direction.getStepZ()*0.46875D;
            xOffset = (double)direction.getStepX()*0.46875D;
        }else{
            yOffset = 0.46875D;
        }

        try {
            stack.pushPose();
            stack.translate(xOffset, yOffset, zOffset);
            stack.mulPose(Axis.XP.rotationDegrees(xRot));
            stack.mulPose(Axis.YP.rotationDegrees(yRot));
            stack.mulPose(Axis.ZP.rotationDegrees(zRot));

            cloth.clothState.submit(stack, nodeCollector, cloth.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            stack.popPose();
        } catch (NullPointerException e) {
            throw new RuntimeException("No baked model registered to render for the table cloth. report to mod author", e);
        }
        stack.popPose();
    }
}