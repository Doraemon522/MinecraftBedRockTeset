package cn.thegoodboys.minecraftrockteset;

import cn.nukkit.plugin.PluginBase;
import cn.thegoodboys.minecraftrockteset.listener.WitherBowListener;
import lombok.Getter;

public final class MinecraftRockTeset extends PluginBase {

    @Getter
    public static MinecraftRockTeset instance;

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;
        getServer().getPluginManager().registerEvents(new WitherBowListener(),this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
