package com.shadowmod.data;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class ShadowProvider implements ICapabilitySerializable<NBTTagCompound> {
    private final IShadowData data = new ShadowData();

    @Override
    public boolean hasCapability(@Nonnull Capability<?> cap, @Nullable EnumFacing facing) {
        return cap == ShadowCapability.SHADOW;
    }

    @Nullable
    @Override
    public <T> T getCapability(@Nonnull Capability<T> cap, @Nullable EnumFacing facing) {
        return cap == ShadowCapability.SHADOW ? ShadowCapability.SHADOW.cast(data) : null;
    }

    @Override
    public NBTTagCompound serializeNBT() {
        return data.serialize();
    }

    @Override
    public void deserializeNBT(NBTTagCompound nbt) {
        data.deserialize(nbt);
    }
}
