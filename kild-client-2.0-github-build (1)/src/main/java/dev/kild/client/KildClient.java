package dev.kild.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class KildClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> renderHud(drawContext));
    }

    private void renderHud(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        int x = 8;
        int y = 8;
        int panelWidth = 142;
        int panelHeight = 62;

        // Dark translucent panel with a violet neon-style border.
        context.fill(x, y, x + panelWidth, y + panelHeight, 0xB9100B1C);
        context.fill(x, y, x + panelWidth, y + 2, 0xFFB44CFF);
        context.fill(x, y, x + 2, y + panelHeight, 0xFFB44CFF);
        context.fill(x + panelWidth - 2, y, x + panelWidth, y + panelHeight, 0xFF7A2CFF);
        context.fill(x, y + panelHeight - 2, x + panelWidth, y + panelHeight, 0xFF7A2CFF);

        int textX = x + 8;
        int textY = y + 7;
        context.drawText(client.textRenderer,
                Text.literal("KILD CLIENT").formatted(Formatting.LIGHT_PURPLE, Formatting.BOLD),
                textX, textY, 0xFFFFFFFF, true);
        context.drawText(client.textRenderer,
                Text.literal("FPS: " + client.getCurrentFps()),
                textX, textY + 16, 0xFFE7D5FF, true);

        double px = client.player.getX();
        double py = client.player.getY();
        double pz = client.player.getZ();
        String coords = String.format(java.util.Locale.ROOT, "XYZ: %.1f %.1f %.1f", px, py, pz);
        context.drawText(client.textRenderer, Text.literal(coords), textX, textY + 32, 0xFFE7D5FF, true);
    }
}
