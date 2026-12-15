package com.shadowmod.spawn;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.DimensionManager;

/** Zona del spawn: centro y radio (cilindro, ignora la altura). Se guarda con el mundo. */
public class SpawnData extends WorldSavedData {
    private static final String ID = "shadow_spawn";

    public BlockPos center = BlockPos.ORIGIN;
    public boolean custom = false;
    public int radius = 32;

    public SpawnData() { super(ID); }
    public SpawnData(String name) { super(name); }

    @Override
    public void readFromNBT(NBTTagCompound t) {
        custom = t.getBoolean("custom");
        center = new BlockPos(t.getInteger("x"), t.getInteger("y"), t.getInteger("z"));
        radius = t.hasKey("radius") ? t.getInteger("radius") : 32;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound t) {
        t.setBoolean("custom", custom);
        t.setInteger("x", center.getX());
        t.setInteger("y", center.getY());
        t.setInteger("z", center.getZ());
        t.setInteger("radius", radius);
        return t;
    }

    public static SpawnData get() {
        World overworld = DimensionManager.getWorld(0);
        MapStorage storage = overworld.getMapStorage();
        SpawnData d = (SpawnData) storage.getOrLoadData(SpawnData.class, ID);
        if (d == null) {
            d = new SpawnData();
            storage.setData(ID, d);
        }
        return d;
    }

    public BlockPos getCenter() {
        return custom ? center : DimensionManager.getWorld(0).getSpawnPoint();
    }

    public boolean contains(World w, BlockPos p) {
        if (w.provider.getDimension() != 0) return false;
        BlockPos c = getCenter();
        double dx = p.getX() - c.getX();
        double dz = p.getZ() - c.getZ();
        return dx * dx + dz * dz <= (double) radius * radius;
    }
}
