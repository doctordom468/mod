package com.shadowmod.data;

import net.minecraft.nbt.NBTTagCompound;

public class ShadowData implements IShadowData {
    private static final String[] HERO_RANKS = {"Novato", "Héroe", "Súper héroe", "Leyenda"};
    private static final String[] VILLAIN_RANKS = {"Matón", "Villano", "Supervillano", "Señor del Mal"};

    private ShadowSide side = ShadowSide.NONE;
    private String power = "";
    private int bosses = 0;
    private int coins = 0;

    public ShadowSide getSide() { return side; }
    public void setSide(ShadowSide s) { side = s; }
    public String getPower() { return power; }
    public void setPower(String p) { power = p == null ? "" : p; }
    public int getBossesDefeated() { return bosses; }
    public void setBossesDefeated(int n) { bosses = Math.max(0, n); }
    public int getCoins() { return coins; }
    public void setCoins(int c) { coins = Math.max(0, c); }

    public int getRankIndex() {
        if (bosses >= 10) return 3;
        if (bosses >= 5) return 2;
        if (bosses >= 1) return 1;
        return 0;
    }

    public String getRankName() {
        if (side == ShadowSide.NONE) return "Sin bando";
        String[] names = side == ShadowSide.HERO ? HERO_RANKS : VILLAIN_RANKS;
        return names[getRankIndex()];
    }

    public NBTTagCompound serialize() {
        NBTTagCompound t = new NBTTagCompound();
        t.setString("side", side.name());
        t.setString("power", power);
        t.setInteger("bosses", bosses);
        t.setInteger("coins", coins);
        return t;
    }

    public void deserialize(NBTTagCompound t) {
        try {
            side = ShadowSide.valueOf(t.getString("side"));
        } catch (IllegalArgumentException e) {
            side = ShadowSide.NONE;
        }
        power = t.getString("power");
        bosses = t.getInteger("bosses");
        coins = t.getInteger("coins");
    }
}
