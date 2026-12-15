package com.shadowmod.command;

import com.shadowmod.data.IShadowData;
import com.shadowmod.data.ShadowCapability;
import com.shadowmod.data.ShadowSide;
import com.shadowmod.spawn.SpawnData;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShadowCommand extends CommandBase {
    @Override public String getName() { return "shadow"; }

    @Override
    public String getUsage(ICommandSender s) {
        return "/shadow <info | bando <heroe|villano> | poder <id> | monedas <n> | jefe | setspawn | radio <n>>";
    }

    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public boolean checkPermission(MinecraftServer server, ICommandSender sender) { return true; }

    private void requireOp(ICommandSender s) throws CommandException {
        if (!s.canUseCommand(2, getName())) throw new CommandException("Solo los administradores pueden usar esto.");
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 0) throw new WrongUsageException(getUsage(sender));
        EntityPlayerMP p = getCommandSenderAsPlayer(sender);
        IShadowData d = p.getCapability(ShadowCapability.SHADOW, null);
        if (d == null) throw new CommandException("Sin datos de Shadow.");

        switch (args[0].toLowerCase()) {
            case "info":
                msg(p, "Bando: " + d.getSide() + " | Rango: " + d.getRankName()
                        + " | Poder: " + (d.getPower().isEmpty() ? "ninguno" : d.getPower())
                        + " | Jefes: " + d.getBossesDefeated() + " | Monedas: " + d.getCoins());
                break;
            case "bando":
                requireOp(sender);
                if (args.length < 2) throw new WrongUsageException("/shadow bando <heroe|villano>");
                d.setSide(args[1].equalsIgnoreCase("villano") ? ShadowSide.VILLAIN : ShadowSide.HERO);
                msg(p, "Bando: " + d.getSide());
                break;
            case "poder":
                requireOp(sender);
                if (args.length < 2) throw new WrongUsageException("/shadow poder <id>");
                d.setPower(args[1]);
                msg(p, "Poder: " + args[1]);
                break;
            case "monedas":
                requireOp(sender);
                if (args.length < 2) throw new WrongUsageException("/shadow monedas <n>");
                d.setCoins(d.getCoins() + parseInt(args[1]));
                msg(p, "Monedas: " + d.getCoins());
                break;
            case "jefe": // prueba: suma un jefe derrotado
                requireOp(sender);
                d.setBossesDefeated(d.getBossesDefeated() + 1);
                msg(p, "Jefes: " + d.getBossesDefeated() + " | Rango: " + d.getRankName());
                break;
            case "setspawn":
                requireOp(sender);
                SpawnData sd = SpawnData.get();
                sd.center = new BlockPos(p.posX, p.posY, p.posZ);
                sd.custom = true;
                sd.markDirty();
                msg(p, "Spawn definido aquí (radio " + sd.radius + ").");
                break;
            case "radio":
                requireOp(sender);
                if (args.length < 2) throw new WrongUsageException("/shadow radio <n>");
                SpawnData sd2 = SpawnData.get();
                sd2.radius = parseInt(args[1], 4, 512);
                sd2.markDirty();
                msg(p, "Radio del spawn: " + sd2.radius);
                break;
            default:
                throw new WrongUsageException(getUsage(sender));
        }
    }

    private static void msg(EntityPlayerMP p, String s) {
        p.sendMessage(new TextComponentString("[Shadow] " + s));
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos pos) {
        if (args.length == 1)
            return getListOfStringsMatchingLastWord(args, Arrays.asList("info", "bando", "poder", "monedas", "jefe", "setspawn", "radio"));
        if (args.length == 2 && args[0].equalsIgnoreCase("bando"))
            return getListOfStringsMatchingLastWord(args, Arrays.asList("heroe", "villano"));
        return Collections.emptyList();
    }
}
