package com.shadowmod.data;

import com.shadowmod.ShadowMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CapabilityEvents {
    @SubscribeEvent
    public void attach(AttachCapabilitiesEvent<Entity> e) {
        if (e.getObject() instanceof EntityPlayer) {
            e.addCapability(new ResourceLocation(ShadowMod.MODID, "data"), new ShadowProvider());
        }
    }

    /** Conserva el progreso al morir / volver del End. */
    @SubscribeEvent
    public void clone(PlayerEvent.Clone e) {
        IShadowData old = e.getOriginal().getCapability(ShadowCapability.SHADOW, null);
        IShadowData nu = e.getEntityPlayer().getCapability(ShadowCapability.SHADOW, null);
        if (old != null && nu != null) nu.deserialize(old.serialize());
    }
}
