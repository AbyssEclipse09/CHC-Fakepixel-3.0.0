package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

public class CHCRenderer {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderWorld(RenderWorldLastEvent event) {
        if (!CHCState.beaconEnabled
                || CHCState.target == null
                || mc.thePlayer == null
                || mc.theWorld == null) {
            return;
        }

        double x = CHCState.target.x
                - mc.getRenderManager().viewerPosX;
        double z = CHCState.target.z
                - mc.getRenderManager().viewerPosZ;

        double y = -mc.getRenderManager().viewerPosY;
        double height = 256.0;

        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);

        try {
            GL11.glDisable(GL11.GL_TEXTURE_2D);
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            GL11.glDepthMask(false);
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glBlendFunc(
                    GL11.GL_SRC_ALPHA,
                    GL11.GL_ONE_MINUS_SRC_ALPHA
            );

            GL11.glLineWidth(3.0F);

            float red = CHCConfig.beaconRed / 255.0F;
            float green = CHCConfig.beaconGreen / 255.0F;
            float blue = CHCConfig.beaconBlue / 255.0F;

            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer renderer = tessellator.getWorldRenderer();

            renderer.begin(
                    GL11.GL_LINES,
                    DefaultVertexFormats.POSITION_COLOR
            );

            renderer.pos(x, y, z)
                    .color(red, green, blue, 1.0F)
                    .endVertex();

            renderer.pos(x, y + height, z)
                    .color(red, green, blue, 0.15F)
                    .endVertex();

            tessellator.draw();

        } finally {
            GL11.glPopAttrib();
        }
    }
}
