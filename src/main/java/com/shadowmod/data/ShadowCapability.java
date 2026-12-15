package com.shadowmod.data;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;

public class ShadowCapability {
    @CapabilityInject(IShadowData.class)
    public static Capability<IShadowData> SHADOW = null;

    public static void register() {
        CapabilityManager.INSTANCE.register(IShadowData.class, new Capability.IStorage<IShadowData>() {
            @Override
            public NBTBase writeNBT(Capability<IShadowData> cap, IShadowData inst, EnumFacing side) {
                return inst.serialize();
            }

            @Override
            public void readNBT(Capability<IShadowData> cap, IShadowData inst, EnumFacing side, NBTBase nbt) {
                inst.deserialize((NBTTagCompound) nbt);
            }
        }, ShadowData::new);
    }
}
