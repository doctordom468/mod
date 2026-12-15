package com.shadowmod.data;

import net.minecraft.nbt.NBTTagCompound;

public interface IShadowData {
    ShadowSide getSide();
    void setSide(ShadowSide side);

    /** Poder activo (id de texto, ej. "superspeed"). Vacío = ninguno. */
    String getPower();
    void setPower(String power);

    int getBossesDefeated();
    void setBossesDefeated(int n);

    int getCoins();
    void setCoins(int coins);

    /** Rango según jefes derrotados: 0, 1, 5, 10 -> índices 0..3. */
    int getRankIndex();
    String getRankName();

    NBTTagCompound serialize();
    void deserialize(NBTTagCompound tag);
}
