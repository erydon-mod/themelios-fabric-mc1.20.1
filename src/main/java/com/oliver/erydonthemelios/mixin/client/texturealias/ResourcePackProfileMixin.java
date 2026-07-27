package com.oliver.erydonthemelios.mixin.client.texturealias;

import com.oliver.erydonthemelios.client.texturealias.FamilyTextureAliasCoordinator;
import net.fabricmc.fabric.impl.resource.loader.GroupResourcePack;
import net.fabricmc.fabric.impl.resource.loader.ResourcePackSourceTracker;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackProfile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ResourcePackProfile.class, priority = 900)
abstract class ResourcePackProfileMixin {
    @Inject(method = "createResourcePack", at = @At("RETURN"), cancellable = true)
    private void themelios$wrapExactTextureAliasPack(
            CallbackInfoReturnable<ResourcePack> info
    ) {
        ResourcePack pack = info.getReturnValue();
        if (pack instanceof GroupResourcePack) {
            return;
        }

        ResourcePack wrapped =
                FamilyTextureAliasCoordinator.wrapFamilyNamespaces(pack);
        if (wrapped == pack) {
            return;
        }

        ResourcePackSourceTracker.setSource(
                wrapped,
                ResourcePackSourceTracker.getSource(pack)
        );
        info.setReturnValue(wrapped);
    }
}
