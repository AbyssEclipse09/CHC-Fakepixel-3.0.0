package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = CHCFakepixel.MODID,
    name = CHCFakepixel.NAME,
    version = CHCFakepixel.VERSION,
    acceptedMinecraftVersions = "[1.8.9]"
)
public class CHCFakepixel {

    public static final String MODID = "chcfakepixel";
    public static final String NAME = "CHC Fakepixel";
    public static final String VERSION = "3.0.0";

    public static Minecraft mc;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        mc = Minecraft.getMinecraft();

        CHCState.initialize();

        MinecraftForge.EVENT_BUS.register(new CHCHUD());
        MinecraftForge.EVENT_BUS.register(new CHCRenderer());

        ClientCommandHandler.instance.registerCommand(
            new CHCCommand()
        );
    }
}
