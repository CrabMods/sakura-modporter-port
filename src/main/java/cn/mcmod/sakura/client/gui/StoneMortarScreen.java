package cn.mcmod.sakura.client.gui;

import cn.mcmod.sakura.SakuraMod;
import cn.mcmod.sakura.container.StoneMortarContainer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class StoneMortarScreen extends com.modporter.generated.sakura.v2612.client.gui.LegacyContainerScreen<StoneMortarContainer> {

    private static final Identifier BACKGROUND_TEXTURE = Identifier.fromNamespaceAndPath(SakuraMod.MODID, "textures/gui/stonemortar.png");

    public StoneMortarScreen(StoneMortarContainer screenContainer, Inventory inv, Component titleIn) {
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
        int n = this.menu.getRolling();
        ms.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, this.leftPos + 81, this.topPos + 33, 176, n * 16, 14, 16, 256, 256, com.modporter.generated.sakura.v2612.client.LegacyGuiTint.currentColor());
        // Render progress arrow
        int l = this.menu.getProgressionRoll();
        ms.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, this.leftPos + 80, this.topPos + 49, 190, l * 6, 16, 6, 256, 256, com.modporter.generated.sakura.v2612.client.LegacyGuiTint.currentColor());
    }
}
