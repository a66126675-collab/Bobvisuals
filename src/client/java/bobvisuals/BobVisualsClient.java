package bobvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class BobVisualsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
            VanillaHudElements.HOTBAR,
            Identifier.of("bobvisuals", "durability"),
            (context, tickCounter) -> {
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc.player == null) return;

                ItemStack stack = mc.player.getMainHandStack();
                if (!stack.isDamageable()) return;

                int left = stack.getMaxDamage() - stack.getDamage();
                context.drawTextWithShadow(mc.textRenderer, "Осталось: " + left, 10, 10, 0xFFFFFF);
            }
        );
    }
}
