package net.poweredbyhate.wildtp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;

final class TownyHook
{
    private static Plugin towny;
    private static Object api;
    private static Method isWilderness;

    private TownyHook() {}

    static void setup()
    {
        towny = null;
        Plugin plugin = Bukkit.getPluginManager().getPlugin("Towny");
        if (plugin == null || !plugin.isEnabled()) return;
        try
        {
            Class<?> clazz = Class.forName("com.palmergames.bukkit.towny.TownyAPI", true, plugin.getClass().getClassLoader());
            api = clazz.getMethod("getInstance").invoke(null);
            isWilderness = clazz.getMethod("isWilderness", Location.class);
            towny = plugin;
        }
        catch (Throwable e)
        {
            WildTP.instace.getLogger().warning("Could not hook into Towny: " + e);
        }
    }

    static boolean isTowny(Plugin plugin)
    {
        return towny != null && towny == plugin;
    }

    static boolean isWilderness(Location location)
    {
        if (towny == null) return true;
        try
        {
            return (Boolean) isWilderness.invoke(api, location);
        }
        catch (Throwable e)
        {
            WildTP.debug("towny check failed: " + e);
            return false;
        }
    }
}
