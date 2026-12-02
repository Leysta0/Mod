package com.modpackbadge.mixin;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
	@Inject(
		method = "extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V",
		at = @At("TAIL")
	)
	private void modpackbadge$addBadge(Entity entity, EntityRenderState state, float partialTicks, CallbackInfo ci) {
		// Real players only: mannequins share the player render state, so test the entity.
		if (!(entity instanceof Player) || state.nameTag == null) {
			return;
		}

		// Never add the badge twice.
		if (state.nameTag.getString().startsWith("")) {
			return;
		}

		// The original is appended as a child, so its colors and formatting stay.
		state.nameTag = Component.literal(" ").append(state.nameTag);
	}
}
