package cn.mcmod.sakura.client.gui;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.container.CookingPotContainer;
import com.modporter.generated.sakura.compat.RenderUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CookingPotScreen extends com.modporter.generated.sakura.v2612.client.gui.LegacyContainerScreen<CookingPotContainer> {

    private static final Identifier BACKGROUND_TEXTURE = Identifier.fromNamespaceAndPath(SakuraMod.MODID, "textures/gui/pot.png");

    public CookingPotScreen(CookingPotContainer screenContainer, Inventory inv, Component titleIn) {
        super(screenContainer, inv, titleIn, 176, 166);
        this.leftPos = 0;
        this.topPos = 0;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor ms, final int mouseX, final int mouseY, float partialTicks) {
        this.extractBackground(ms, mouseX, mouseY, partialTicks);
        super.extractRenderState(ms, mouseX, mouseY, partialTicks);
        this.renderTooltip(ms, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphicsExtractor ms, int mouseX, int mouseY) {
        super.renderLabels(ms, mouseX, mouseY);
        ms.text(this.font, this.playerInventoryTitle, 8, this.imageHeight - 96 + 2, 0xFF404040, false);
    }

    @Override
    protected void renderBg(GuiGraphicsExtractor ms, float partialTicks, int mouseX, int mouseY) {
        // Render UI background
        if (this.minecraft == null) {
            return;
        }
        //        RenderUtils.setup(BACKGROUND_TEXTURE);
        ms.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256, com.modporter.generated.sakura.v2612.client.LegacyGuiTint.currentColor());
        if (this.menu.isHeated()) {
            ms.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, this.leftPos + 101, this.topPos + 52, 176, 0, 18, 18, 256, 256, com.modporter.generated.sakura.v2612.client.LegacyGuiTint.currentColor());
        }
        // Render progress arrow
        int l = this.menu.getCookProgressionScaled();
        ms.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, this.leftPos + 98, this.topPos + 34, 176, 18, l + 1, 17, 256, 256, com.modporter.generated.sakura.v2612.client.LegacyGuiTint.currentColor());
        this.menu.tileEntity.getFluidTank().ifPresent(fluidTank -> {
            int heightInd = (int) (52.0F * ((float) fluidTank.getFluidAmount() / (float) fluidTank.getCapacity()));
            if (heightInd > 0) {
                RenderUtils.renderFluidStack(ms, this.leftPos + 17, this.topPos + 69 - heightInd, 16, heightInd, 0.0F, fluidTank.getFluid());
            }
        });
    }
}
