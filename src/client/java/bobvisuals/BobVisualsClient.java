package bobvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class BobVisualsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
            VanillaHudElements.HOTBAR,
            ResourceLocation.fromNamespaceAndPath("bobvisuals", "durability"),
            (graphics, deltaTracker) -> {
                Minecraft mc = Minecraft.getInstance();
                if (mc.player == null) return;

                ItemStack stack = mc.player.getMainHandItem();
                if (!stack.isDamageableItem()) return;

                int left = stack.getMaxDamage() - stack.getDamageValue();
                graphics.drawString(mc.font, "Осталось: " + left, 10, 10, 0xFFFFFFFF);
            }
        );
    }
}
