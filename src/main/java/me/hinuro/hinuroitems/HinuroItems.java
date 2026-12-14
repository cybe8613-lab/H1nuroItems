
package me.hinuro.hinuroitems;

import org.bukkit.plugin.java.JavaPlugin;

public final class HinuroItems extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("HinuroItems успешно запущен!");
        getLogger().info("Версия: " + getDescription().getVersion());
    }

    @Override
    public void onDisable() {
        getLogger().info("HinuroItems выключен.");
    }
}
