package iris.com.lwapiya;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Random;
@OnlyIn(Dist.CLIENT)
public class MyPostShaderHandler {
    private static ShaderInstance fisheye = null;
    private static float shakeIntensity = 0.0f;
    private static float shakeDuration = 0.0f;
    private static final Random random = new Random();
    private static float currentOffsetX = 0.0f;
    private static float currentOffsetY = 0.0f;
    private static boolean tickHandlerRegistered = false;
    public static void registerShaders(RegisterShadersEvent event) {
        ResourceProvider provider = event.getResourceProvider();
        ShaderInstance shader;
        try {
            shader = new ShaderInstance(
                    provider,
                    ResourceLocation.fromNamespaceAndPath(Lwapiya.MODID, "fisheye"),
                    DefaultVertexFormat.POSITION_TEX
            );
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        event.registerShader(shader, s -> fisheye = s);
        initKeybind();
    }

    public static void initKeybind() {
        if (!tickHandlerRegistered) {
            MinecraftForge.EVENT_BUS.addListener(MyPostShaderHandler::onClientTick);
            tickHandlerRegistered = true;
        }
    }
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        if (mc.getWindow() == null) return;
        if (GLFW.glfwGetKey(mc.getWindow().getWindow(), GLFW.GLFW_KEY_R) == GLFW.GLFW_PRESS) {
            triggerShake(0.6f, 0.3f);
        }
        if (shakeDuration > 0) {
            float deltaTime = 0.05f;
            shakeDuration -= deltaTime;

            if (shakeDuration <= 0) {
                shakeIntensity = 0;
                currentOffsetX = 0;
                currentOffsetY = 0;
            } else {
                float t = shakeDuration / 0.3f;
                float intensity = shakeIntensity * t;
                currentOffsetX = (random.nextFloat() - 0.5f) * intensity * 0.08f;
                currentOffsetY = (random.nextFloat() - 0.5f) * intensity * 0.08f;
            }
        }
    }
    public static void triggerShake(float intensity, float duration) {
        shakeIntensity = intensity;
        shakeDuration = duration;
    }
    public static boolean isShaking() {
        return shakeDuration > 0;
    }
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL) return;
        if (fisheye == null) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.getMainRenderTarget() == null) return;
        int mainColorTexture = mc.getMainRenderTarget().getColorTextureId();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(() -> fisheye);
        float fishStrength = 0.65f;
        fisheye.safeGetUniform("Strength").set(fishStrength);
        if (fisheye.safeGetUniform("ShakeOffset") != null) {
            fisheye.safeGetUniform("ShakeOffset").set(currentOffsetX, currentOffsetY);
        }
        RenderSystem.activeTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
        RenderSystem.bindTexture(mainColorTexture);
        fisheye.setSampler("DiffuseSampler", mainColorTexture);
        Tesselator tessellator = Tesselator.getInstance();
        BufferBuilder buffer = tessellator.getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        buffer.vertex(-1.0, -1.0, 0.0).uv(0, 0).endVertex();
        buffer.vertex( 1.0, -1.0, 0.0).uv(1, 0).endVertex();
        buffer.vertex( 1.0,  1.0, 0.0).uv(1, 1).endVertex();
        buffer.vertex(-1.0,  1.0, 0.0).uv(0, 1).endVertex();
        tessellator.end();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.setShader(() -> null);
    }
}