package com.shadowmod.spawn;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class SpawnProtectionEvents {

    /** Útil para futuros sistemas (sed, frío, calor...): ¿esta entidad está en el spawn? */
    public static boolean isInSpawn(Entity e) {
        return !e.world.isRemote && SpawnData.get().contains(e.world, e.getPosition());
    }

    /** Los admins (nivel 2+) pueden construir en el spawn. */
    private static boolean canBuild(EntityPlayer p) {
        return p.canUseCommand(2, "shadow");
    }

    // --- Nadie hace daño: golpes, poderes, magia (todo menos vacío y /kill) ---
    @SubscribeEvent
    public void onAttack(LivingAttackEvent e) {
        EntityLivingBase target = e.getEntityLiving();
        if (target.world.isRemote) return;
        if (e.getSource().canHarmInCreative()) return;
        boolean inZone = isInSpawn(target);
        Entity src = e.getSource().getTrueSource();
        if (!inZone && src != null) inZone = isInSpawn(src);
        if (inZone) e.setCanceled(true);
    }

    // --- No entran mobs ni jefes ---
    @SubscribeEvent
    public void onJoin(EntityJoinWorldEvent e) {
        if (e.getWorld().isRemote) return;
        if (e.getEntity() instanceof IMob && isInSpawn(e.getEntity())) e.setCanceled(true);
    }

    @SubscribeEvent
    public void onLivingUpdate(LivingEvent.LivingUpdateEvent e) {
        Entity en = e.getEntity();
        if (en.world.isRemote || !(en instanceof IMob) || en.ticksExisted % 10 != 0) return;
        if (isInSpawn(en)) en.setDead();
    }

    // --- No se rompe ni se pone nada (salvo admins) ---
    @SubscribeEvent
    public void onBreak(BlockEvent.BreakEvent e) {
        if (e.getWorld().isRemote) return;
        if (SpawnData.get().contains(e.getWorld(), e.getPos()) && !canBuild(e.getPlayer())) e.setCanceled(true);
    }

    @SubscribeEvent
    public void onPlace(BlockEvent.PlaceEvent e) {
        if (e.getWorld().isRemote) return;
        if (SpawnData.get().contains(e.getWorld(), e.getPos()) && !canBuild(e.getPlayer())) e.setCanceled(true);
    }

    @SubscribeEvent
    public void onExplosion(ExplosionEvent.Detonate e) {
        World w = e.getWorld();
        if (w.isRemote) return;
        SpawnData d = SpawnData.get();
        e.getAffectedBlocks().removeIf(p -> d.contains(w, p));
        e.getAffectedEntities().removeIf(en -> d.contains(w, en.getPosition()));
    }

    // --- Sin hambre en el spawn (sed/frío/calor se añadirán con su sistema) ---
    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent e) {
        if (e.phase != TickEvent.Phase.END || e.player.world.isRemote) return;
        if (e.player.ticksExisted % 20 != 0) return;
        if (isInSpawn(e.player)) e.player.getFoodStats().addStats(20, 1.0F);
    }
}
