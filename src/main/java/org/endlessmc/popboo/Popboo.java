package org.endlessmc.popboo;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import org.endlessmc.popboo.command.PopbooCommand;
import org.endlessmc.popboo.compat.MaterialMatcher;
import org.endlessmc.popboo.compat.SchedulerFacade;
import org.endlessmc.popboo.config.PopbooConfig;
import org.endlessmc.popboo.listener.BambooBurnListener;
import org.endlessmc.popboo.listener.BambooFuelListener;
import org.endlessmc.popboo.listener.ExplosionChainListener;
import org.endlessmc.popboo.service.PopbooService;

public final class Popboo extends JavaPlugin {

    private PopbooConfig popbooConfig;
    private PopbooService service;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadPopbooConfig();

        SchedulerFacade scheduler = new SchedulerFacade(this);
        MaterialMatcher matcher = new MaterialMatcher();
        this.service = new PopbooService(getLogger(), scheduler, matcher, popbooConfig);

        getServer().getPluginManager().registerEvents(new BambooBurnListener(service), this);
        getServer().getPluginManager().registerEvents(new BambooFuelListener(service), this);
        getServer().getPluginManager().registerEvents(new ExplosionChainListener(service), this);

        PluginCommand command = getCommand("popboo");
        if (command != null) {
            command.setExecutor(new PopbooCommand(this));
        }
    }

    @Override
    public void onDisable() {
        if (service != null) {
            service.shutdown();
        }
    }

    public void reloadPopbooConfig() {
        reloadConfig();
        this.popbooConfig = PopbooConfig.from(getConfig());
        if (service != null) {
            service.reloadConfig(popbooConfig);
        }
    }
}
